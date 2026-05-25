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
import com.example.cyhealthfrontend.patient.diagnoses.DiagnosesAdapter;
import com.example.cyhealthfrontend.patient.diagnoses.Diagnosis;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Diagnoses Activity that displays a Patient's Diagnoses, be it previous or current.
 *
 */
public class DiagnosesActivity extends AppCompatActivity implements View.OnClickListener{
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
     * ListView displaying this Patient's diagnosis.
     */
    private ListView list;
    /**
     * ArrayList containing this Patient's diagnoses.
     */
    private ArrayList<Diagnosis> diagnoses = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diagnoses);

        // initialize views:

        // get ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 0);

        // get data:
        //TODO: make sure this URL is real
        url = Const.URL_GET_DIAGNOSES.replace("%s", String.valueOf(id));
        rq = Volley.newRequestQueue(this);
        getData();
        setList();

        // initialize buttons:

    }


    @Override
    public void onClick(View v) {
        // return to home:
    }


    private void getData()  {
        //TODO: test
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                Log.i("Message", response.toString());
                for (int i = 0; i < response.length(); ++i) {
                    try {
                        JSONObject obj = response.getJSONObject(i);

                        // extract Diagnosis data:
                        String name = obj.getString("name");
                        String comments = obj.getString("comments");
                        JSONArray arr = obj.getJSONArray("dateDiagnosed");
                        LocalDate dateDiagnosed = LocalDate.of(arr.getInt(0), arr.getInt(1), arr.getInt(2));

                        // set list:
                        diagnoses.add(new Diagnosis(name, comments, dateDiagnosed));
                        setList();
                    } catch (JSONException e) {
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
        DiagnosesAdapter adapter = new DiagnosesAdapter(getApplicationContext(), 0, diagnoses);
        list.setAdapter(adapter);
    }
}