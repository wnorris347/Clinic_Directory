package com.example.em_demo_2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.example.em_demo_2.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RequestActivity extends AppCompatActivity implements View.OnClickListener {

    private String url = Const.SERVER_URL;
    private String presc_url = Const.URL_GET_USER_PRESCS_ARRAY;

    /**
     * Items to be used on this page:
     */
    private Button submit;
    private ListView list;
    private ArrayList<Prescription> prescriptionList = new ArrayList<Prescription>();
    private ArrayList<Prescription> refillList = new ArrayList<Prescription>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);

        submit = (Button) findViewById(R.id.submit_request);
        list = (ListView) findViewById(R.id.prescriptionList);

        //pulling from database to retrieve our generic users' prescriptions:
        StringRequest strReq = new StringRequest(Request.Method.GET, presc_url, new Response.Listener<String>()
        {
            @Override
            public void onResponse(String response) {
                try{
                    JSONObject object = new JSONObject(response);
                    JSONArray arr = object.getJSONArray("prescriptions");

                    //get each prescription from the array:
                    for (int i = 0; i < arr.length() - 1; ++i)  {
                        //get all instance variables from the prescription:
                        JSONObject obj1 = arr.getJSONObject(i);
                        String name = obj1.getString("name");
                        int dosage = Integer.parseInt(obj1.getString("dosage"));
                        int amount = obj1.getInt("amount");

                        Prescription p = new Prescription(name, dosage, amount);
                        prescriptionList.add(p);
                    }
                }   catch (JSONException e) {
                    e.printStackTrace();
                }
                setListView();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error)    {

            }
        });

        submit.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.submit_request)  {
         Intent intent = new Intent(this, MainActivity.class);
         //TODO: check which prescriptions were selected and push that information to the next screen
         startActivity(intent);
        }
    }

    /**
     *
     * @author emmieb
     *
     * Sets up the list view by displaying each of the items in the ListView body.
     *
     */
    private void setListView()  {
        PrescriptionAdapter adapter = new PrescriptionAdapter(getApplicationContext(), 0, prescriptionList);
        list.setAdapter(adapter);
    }


    /**
     * Stuff that was essentially copied from the Volley tutorial:
     */
//    private void getRequest() {
//        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(url, new Response.Listener<JSONArray>() {
//            @Override
//            public void onResponse(JSONArray response) {
//                //textview that displays response
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                //print error message
//            }
//        }) {
//            @Override
//            public Map<String, String> getHeaders() throws AuthFailureError {
//                HashMap<String, String> headers = new HashMap<String, String>();
//                //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                //                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> params = new HashMap<String, String>();
//                //                params.put("param1", "value1");
//                //                params.put("param2", "value2");
//                return params;
//            }
//        };
//
//        //add request to request queue:
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrayRequest);
//    }
//
//    private void postRequest()  {
//        // Convert input to JSONObject
//        JSONObject postBody = null;
//        try{
//            // etRequest should contain a JSON object string as your POST body
//            // similar to what you would have in POSTMAN-body field
//            // and the fields should match with the object structure of @RequestBody on sb
//            //postBody = new JSONObject(etRequest.getText().toString());
//        } catch (Exception e){
//            e.printStackTrace();
//        }
//
//        JsonObjectRequest request = new JsonObjectRequest(
//                Request.Method.POST,
//                url,
//                postBody,
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        //tvResponse.setText(response.toString());
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        //tvResponse.setText(error.getMessage());
//                    }
//                }
//        )
//        {
//            @Override
//            public Map<String, String> getHeaders() throws AuthFailureError {
//                HashMap<String, String> headers = new HashMap<String, String>();
//                //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                //                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> params = new HashMap<String, String>();
//                //                params.put("param1", "value1");
//                //                params.put("param2", "value2");
//                return params;
//            }
//        };
//
//        // Adding request to request queue
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
//    }
}