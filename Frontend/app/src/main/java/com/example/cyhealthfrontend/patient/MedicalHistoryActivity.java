package com.example.cyhealthfrontend.patient;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.patient.medicalHistory.MedicalHistory;
import com.example.cyhealthfrontend.patient.medicalHistory.MedicalHistoryAdapter;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * This Activity will allow a Patient to see both their personal and family Medical History. This
 * also allows the Patient to add new Medical History or edit any currently existing Medical
 * History by changing the recipients or adding any comments.
 *
 */
public class MedicalHistoryActivity extends AppCompatActivity implements View.OnClickListener   {
    /**
     * User ID.
     */
    private int id;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * ArrayList comprised of Medical Histories for this Patient.
     */
    private ArrayList<MedicalHistory> history = new ArrayList<>();
    /**
     * ListView displaying Medical History for this Patient.
     */
    private ListView list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medical_history);

        // initialize views:
        list = findViewById(R.id.history);

        // get data:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 0);
        //TODO: make sure this URL is real
        url = Const.URL_GET_HISTORY.replace("%s", String.valueOf(id));
        rq = Volley.newRequestQueue(this);
        getData();
        setList();

        // initialize buttons:
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.add_history).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // go to home page:
        if (v.getId() == R.id.return_home)  {
            Intent intent = new Intent(this, PatientHomePageActivity.class);
            intent.putExtra("id", id);
            startActivity(intent);
        }
        // add more medical history:
        else if (v.getId() == R.id.add_history) {
            //TODO: add medical history page
            Intent intent = new Intent();
            intent.putExtra("id", id);
            startActivity(intent);
        }
    }


    private void getData()  {
        //TODO: test
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                for (int i = 0; i < response.length(); ++i) {
                    Log.i("Message", response.toString());
                    try {
                        JSONObject obj = response.getJSONObject(i);

                        // extract Medical History data:
                        String diagnosis = obj.getString("diagnosis");
                        JSONArray arr = obj.getJSONArray("recipients");
                        ArrayList<String> recipients = new ArrayList<>();
                        for (int j = 0; j < arr.length(); ++j)  {
                            recipients.add(arr.getString(j));
                        }
                        String comments = obj.getString("comments");

                        // add to ArrayList and set ListView:
                        history.add(new MedicalHistory(diagnosis, recipients, comments));
                        setList();
                    } catch (JSONException e)   {
                        Log.e("JSON Error", e.getMessage());
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Failed to get data.");
                Log.e("Volley Error", error.getMessage());
            }
        });
        rq.add(req);
    }


    private void setList()  {
        //TODO: set up MedicalHistoryAdapter
        MedicalHistoryAdapter adapter = new MedicalHistoryAdapter(getApplicationContext(), 0, history);
        list.setAdapter(adapter);
    }
}