package com.example.cyhealthfrontend.receptionist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Em Bradley-DeHaan
 *
 */
/**
 * View where a Receptionist can add a new Patient to the database. The Receptionist
 * can set up the Patient's picture, insurance, contact information, primary provider,
 * etc. Other Patient data is not allowed to be adjusted by the Receptionist.
 *
 */
public class PatientAddActivity extends AppCompatActivity implements View.OnClickListener   {
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * Required Text Fields for creating a new Patient.
     */
    private EditText firstName, lastName, phoneNumber, email, address1, address2, city, state, zip, dob, insurance, ssn, member1;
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
        setContentView(R.layout.activity_patient_add);

        // retrieve Receptionist user id:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 10);
        userType = intent.getStringExtra("userType");
        userInfoID = intent.getIntExtra("userInfoID", 12);
        rq = Volley.newRequestQueue(this);
        url = Const.URL_POST_PATIENT;

        // initialize EditText fields:
        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        phoneNumber = findViewById(R.id.phone_num);
        email = findViewById(R.id.email);
        address1 = findViewById(R.id.address1);
        address2 = findViewById(R.id.address2);
        city = findViewById(R.id.city);
        state = findViewById(R.id.state);
        zip = findViewById(R.id.zip);
        dob = findViewById(R.id.dob);
//        insurance = findViewById(R.id.insurance);
//        ssn = findViewById(R.id.ssn);
//        member1 = findViewById(R.id.member1);

        // initialize buttons:
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.create).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        //go back:
        if (v.getId() == R.id.return_home)  {
            Intent intent = new Intent(this, ReceptionistHomeActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        //submit new patient data:
        else if (v.getId() == R.id.create)  {
            // check that necessary fields are filled:
            if (isFilled()) {
                // collect parameters:
                // date of birth:
                String date = dob.getText().toString();

                // insurance:

                // residential address:
                String address = address1.getText().toString() + ",\n";
                if (!TextUtils.isEmpty(address2.getText()))
                    address += address2.getText().toString() + ",\n";

                address += city.getText().toString() + ", " + state.getText().toString() + " " + zip.getText().toString();

                // set up parameters for the object to be posted:
                Map<String, Object> params = new HashMap<>();
                params.put("firstName", firstName.getText().toString());
                params.put("lastName", lastName.getText().toString());
                params.put("phoneNumber", phoneNumber.getText().toString());
                params.put("userType", 0);
                params.put("userDesc", "patient");
                params.put("email", email.getText().toString());
                params.put("address", address);
                params.put("birthDate", date);

                // send data:
                Log.i("Message to be sent", new JSONObject(params).toString());
                postData(new JSONObject(params));
            }
            else {
                Toast.makeText(getApplicationContext(), "No New Patient Created.", Toast.LENGTH_LONG).show();
            }
            Intent intent = new Intent(this, ReceptionistHomeActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
    }


    private boolean isFilled() {
        return !TextUtils.isEmpty(firstName.getText())
                && !TextUtils.isEmpty(lastName.getText())
                && !TextUtils.isEmpty(phoneNumber.getText())
                && !TextUtils.isEmpty(email.getText())
                && !TextUtils.isEmpty(dob.getText())
                && !TextUtils.isEmpty(address1.getText())
                && !TextUtils.isEmpty(city.getText())
                && !TextUtils.isEmpty(state.getText())
                && !TextUtils.isEmpty(zip.getText());
    }


    private void postData(JSONObject object) {
        JsonObjectRequest req = new JsonObjectRequest(Request.Method.POST, url, object, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                Log.i("Response", response.toString());
                Toast.makeText(getApplicationContext(), "Patient Created Successfully.", Toast.LENGTH_LONG).show();
            }
        }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Patient Creation failed.", Toast.LENGTH_LONG).show();
            }
        })
        {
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
}