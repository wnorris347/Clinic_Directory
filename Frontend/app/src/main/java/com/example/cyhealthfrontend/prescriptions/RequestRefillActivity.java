package com.example.cyhealthfrontend.prescriptions;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.*;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Refill Request page that contains the list of prescriptions for the user that has been
 * logged in. This will include radial checkboxes for the user to then select which prescriptions
 * need to be refilled. A POST request will be sent to the server, changing the boolean variable
 * "needRefill" accordingly.
 *
 */
public class RequestRefillActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * RadioGroup displaying the prescriptions
     */
    private ListView list;
    /**
     * ArrayList containing Prescriptions of the User.
     */
    private ArrayList<Prescription> prescriptionList = new ArrayList<>();
    /**
     * ArrayList containing the IDs of the Prescriptions.
     */
    private ArrayList<Integer> prescIDs = new ArrayList<>();
    /**
     * URL for communicating with the Server.
     */
    private String presc_url = Const.URL_GET_USER_PRESCS_ARRAY;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_refill);

        list = findViewById(R.id.prescriptionList);

        // get data:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 10);
        userInfoID = intent.getIntExtra("userInfoID", 12);
        userType = intent.getStringExtra("userType");
        presc_url = presc_url.replace("%s", String.valueOf(id));
        prescriptionList.clear();
        rq = Volley.newRequestQueue(this);
        getData();
        setButtons();

        // initialize buttons:
        findViewById(R.id.submit_request).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
    }


    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.submit_request) {
            Intent intent = new Intent(this, PrescriptionListActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);

            //check which prescriptions were selected to be refilled:
            int i;
            ArrayList<Prescription> prescSend = new ArrayList<>();
            for (i = 0; i < prescriptionList.size(); ++i)  {
                // if this prescription was checked:
                if ( list != null
                && ((RefillAdapter) list.getAdapter()).getCheckedList().get(i))   {
                    prescSend.add(prescriptionList.get(i));
                }
            }
            //TODO: test if this actually changed the needRefill value:
            if (prescSend.size() > 0) {
                HashMap<String, Object> params = new HashMap<>();
                JSONArray arr = new JSONArray();
                for (i = 0; i < prescSend.size(); ++i) {
                    params.put("id", prescSend.get(i).getId());
                    params.put("drug", prescSend.get(i).getName());
                    params.put("form", prescSend.get(i).getForm());
                    params.put("numDoses", prescSend.get(i).getAmount());
                    params.put("dosage", prescSend.get(i).getDosage() + prescSend.get(i).getUnit());
                    params.put("needRefill", true);

                    // set up JSONObject with parameters and add to JSONArray.
                    JSONObject obj = new JSONObject(params);
                    try {
                        arr.put(i, obj);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                    params.clear();
                }
                presc_url = Const.URL_POST_PRESC.replace("%s", String.valueOf(id));
                postData(arr);
            }
            else
                Toast.makeText(this, "No Refill Request Sent.", Toast.LENGTH_LONG).show();
            startActivity(intent);
        } else if (view.getId() == R.id.return_home) {
            Intent intent = new Intent(this, PrescriptionListActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
    }


    private void getData()  {
        JsonArrayRequest pReq = new JsonArrayRequest(Request.Method.GET, presc_url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                Log.i("Message", response.toString());
                for (int i = 0; i < response.length(); ++i) {
                    try {
                        //get each prescription from the array:
                        JSONObject obj = response.getJSONObject(i);
                        int prescID = obj.getInt("id");
                        String name = obj.getString("drug");
                        String dosage = obj.getString("dosage");
                        String form = obj.getString("form");
                        int amount = obj.getInt("numDoses");
                        boolean needRefill = obj.getBoolean("needRefill");

                        String dStr = "";
                        String uStr = "";
                        for (int j = 0; j < dosage.length(); ++j) {
                            if (dosage.charAt(j) - '0' >= 0 && dosage.charAt(j) - '0' <= 9)
                                dStr += dosage.charAt(j);
                            else
                                uStr += dosage.charAt(j);
                        }

                        int d = Integer.parseInt(dStr);
                        prescriptionList.add(new Prescription(prescID, name, d, uStr, form, amount, needRefill));
                        prescIDs.add(prescID);
                        setButtons();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Failed to get data...", Toast.LENGTH_SHORT).show();
            }
        });
        rq.add(pReq);
    }


    private void postData(JSONArray arr)  {
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.POST, presc_url, arr, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                Log.i("Message", "Response sent Successfully");
                Toast.makeText(getApplicationContext(), "Refill request sent.", Toast.LENGTH_LONG).show();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Refill request failed to send.", Toast.LENGTH_LONG).show();
            }

        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("Accept", "application/json");
                headers.put("key", "Value");
                return headers;
            }
        };
        rq.add(req);
    }

    private void setButtons()   {
        RefillAdapter adapter = new RefillAdapter(getApplicationContext(), 0, prescriptionList);
        list.setAdapter(adapter);
    }
}