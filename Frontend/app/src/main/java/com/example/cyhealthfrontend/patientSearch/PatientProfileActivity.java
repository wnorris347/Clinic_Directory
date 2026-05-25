package com.example.cyhealthfrontend.patientSearch;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * @author Em Bradley-DeHaan
 *
 */
/**
 * Patient Profile page.
 * A User gets directed to this page from the Patient Search Activity as an item click event.
 * This contains a Patient's personal contact information and home address.
 * This Patient Profile View is specifically for the Receptionist's View of Patient Data.
 *
 */
public class PatientProfileActivity extends AppCompatActivity implements View.OnClickListener{
    /**
     * ID of the Receptionist User.
     */
    private int id, userInfoID;
    private String userType;
    /**
     * ID of the Patient User.
     */
    private int patient_id;
    /**
     * Volley RequestQueue.
     */
    private RequestQueue rq;
    /**
     * URL to communicate with the Server.
     */
    private String url = Const.URL_GET_PATIENT;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_profile);

        //establish HTTP URL:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 1);
        userType = intent.getStringExtra("userType");
        patient_id = intent.getIntExtra("patientID", 1);
        url = url.replace("%s", String.valueOf(patient_id));
        rq = Volley.newRequestQueue(getApplicationContext());

        getData();

        //initiate buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        //log out
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        //return to previous page
        else if (v.getId() == R.id.back)    {
            Intent intent = new Intent(this, PatientSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userType", userType);
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        }
    }

    private void getData() {
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                    try {
                        //collect image from server and use for ImageView
                        String fullName = response.getString("firstName") + " " + response.getString("lastName");
                        ((TextView) findViewById(R.id.name)).setText(fullName);
                        ((TextView) findViewById(R.id.phone_number)).setText(response.getString("phoneNumber"));
                        ((TextView) findViewById(R.id.email)).setText(response.getString("email"));
                        ((TextView) findViewById(R.id.dob)).setText(response.getString("birthDate"));
                        ((TextView) findViewById(R.id.address)).setText(response.getString("address"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("Error", e.getMessage());
                    }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error)  {
                Log.e("Error", error.getMessage());
            }
        });
        rq.add(request);
    }
}