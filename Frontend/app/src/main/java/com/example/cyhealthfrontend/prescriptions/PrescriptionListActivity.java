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
import com.example.cyhealthfrontend.drViews.PrescriptionAddActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patient.PatientHomePageActivity;
import com.example.cyhealthfrontend.utils.*;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 * This page contains a list of prescriptions under the user logged in.
 *
 */
public class PrescriptionListActivity extends AppCompatActivity implements View.OnClickListener {

    /**
     * ListView displaying all Prescriptions of the User.
     */
    private ListView list;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * ArrayList containing all Prescriptions of the User.
     */
    private ArrayList<Prescription> prescriptionList = new ArrayList<>();
    /**
     * URL to communicate with the Server.
     */
    private String presc_url = Const.URL_GET_USER_PRESCS_ARRAY;
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prescription_list);

        list = findViewById(R.id.prescriptionList);


        // get ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 10);
        userInfoID = intent.getIntExtra("userInfoID", 12);
        userType = intent.getStringExtra("userType");


        // get data:
        rq = Volley.newRequestQueue(this);
        presc_url = Const.URL_GET_USER_PRESCS_ARRAY.replace("%s", String.valueOf(userInfoID));
        prescriptionList.clear();
        getData();
        setListView();

        findViewById(R.id.request_button).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        // User would like to submit a refill request:
        if (view.getId() == R.id.request_button) {
            Intent intent = new Intent(this, RequestRefillActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // return to home page:
        else if (view.getId() == R.id.return_home) {
            Intent intent = new Intent(this, PatientHomePageActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }

    }


    private void setListView() {
        PrescriptionAdapter adapter = new PrescriptionAdapter(getApplicationContext(), 0, prescriptionList);
        list.setAdapter(adapter);
    }


    private void getData() {
        JsonArrayRequest pReq = new JsonArrayRequest(Request.Method.GET, presc_url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                //clear list to prevent copies
                Log.i("Message", response.toString());
                for (int i = 0; i < response.length(); ++i) {
                    try {
                        //get each prescription from the array:
                        //get all instance variables from the prescription:
                        JSONObject obj = response.getJSONObject(i);
                        int prescId = obj.getInt("id");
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
                        Prescription p = new Prescription(prescId, name, d, uStr, form, amount, needRefill);
                        prescriptionList.add(p);
                        setListView();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Failed to get data...", Toast.LENGTH_SHORT).show();

                //Log.e("JSON Error", Objects.requireNonNull(error.getMessage()));
            }
        });
        rq.add(pReq);
    }
}