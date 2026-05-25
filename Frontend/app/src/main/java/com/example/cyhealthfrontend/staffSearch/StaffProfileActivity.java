package com.example.cyhealthfrontend.staffSearch;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.PixelCopy;
import android.view.View;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * The Staff Profile Activity is only accessible to the Admin. This display's the worker's personal
 * information (not medical) and allows the Admin to change worker permissions if necessary.
 *
 */
public class StaffProfileActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * User ID.
     */
    private int id, userInfoID;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * String representaiton of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_profile);

        // get data:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 2);
        userInfoID = intent.getIntExtra("userInfoID", 25);
        userType = intent.getStringExtra("userType");
        url = Const.URL_GET_USER.replace("%s", String.valueOf(intent.getIntExtra("user id", 0)));
        rq = Volley.newRequestQueue(this);
        getData();

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.back).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        //logout:
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        // go back:
        else if (v.getId() == R.id.back) {
            Intent intent = new Intent(this, StaffSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // change permissions:
    }


    private void getData()  {
        JsonObjectRequest req = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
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
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Failed to retrieve data.");
                Log.e("Volley Error", error.getMessage());
            }
        });
        rq.add(req);
    }


    private void display()  {

    }
}