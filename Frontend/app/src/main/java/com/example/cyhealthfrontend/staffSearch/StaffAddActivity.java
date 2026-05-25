package com.example.cyhealthfrontend.staffSearch;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * The Staff Add Activity allows an Admin to create a new worker User with a specified user type of
 * either "DOCTOR" or "RECEPTIONIST". Each Worker will be assigned a basic username comprised of
 * the first letter of their first name and their last name, with a randomly generated password that
 * can be changed by the user upon logging in the first time.
 *
 */
public class StaffAddActivity extends AppCompatActivity implements View.OnClickListener{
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
     * Required text fields for creating a new staff member.
     */
    private EditText firstName, lastName, email, phoneNumber, address1, address2, city, state, zip, dob, ssn;
    /**
     * Spinner for selecting the type of worker to create.
     */
    private Spinner workerType;
    /**
     * String representaiton of the User's type.
     */
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_add);

        // get ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 2);
        userInfoID = intent.getIntExtra("userInfoID", 25);
        userType = intent.getStringExtra("userType");
        url = Const.URL_GET_USERS;
        rq = Volley.newRequestQueue(this);

        // initialize views:
        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        email = findViewById(R.id.email);
        phoneNumber = findViewById(R.id.phone_num);
        address1 = findViewById(R.id.address1);
        address2 = findViewById(R.id.address2);
        city = findViewById(R.id.city);
        state = findViewById(R.id.state);
        zip = findViewById(R.id.zip);
        dob = findViewById(R.id.dob);
        ssn = findViewById(R.id.ssn);

        // initialize spinner:
        workerType = findViewById(R.id.type);
        ArrayList<String> types = new ArrayList<>();
        types.add("Select Worker Type.");
        types.add("Doctor");
        types.add("Receptionist");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        workerType.setAdapter(adapter);

        // initialize buttons:
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.create).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        // go back:
        if (v.getId() == R.id.return_home)  {
            Intent intent = new Intent(this, StaffSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            Toast.makeText(this, "No Member added.", Toast.LENGTH_LONG).show();
            startActivity(intent);
        }
        // create new staff member:
        else if (v.getId() == R.id.create)  {
            Intent intent = new Intent(this, StaffSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            // check for required fields to be filled:
            if (isFilled()) {
                HashMap<String, Object> params = new HashMap<>();

                // date of birth:
                String[] date = dob.getText().toString().split("/", 3);
                JSONArray dateArr = new JSONArray();
                try {
                    dateArr.put(0, Integer.parseInt(date[2]));
                    dateArr.put(1, Integer.parseInt(date[1]));
                    dateArr.put(2, Integer.parseInt(date[0]));
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                params.put("birthDate", dateArr);

                // name, email, phone number:
                params.put("firstName", firstName.getText().toString());
                params.put("lastName", lastName.getText().toString());
                params.put("email", email.getText().toString());
                params.put("phoneNumber", phoneNumber.getText().toString());
                params.put("ssn", ssn.getText().toString());

                // address:
                String address = address1.getText().toString();
                if (!TextUtils.isEmpty(address2.getText()))
                    address += ",\n" + address2.getText().toString();
                address += (",\n" + city.getText().toString() + ", " + state.getText().toString() + " " + zip.getText().toString());
                params.put("address", address);

                // user type:
                params.put("userType", workerType.getSelectedItemPosition() - 1);
                params.put("userDesc", workerType.getSelectedItem());
                JSONObject info = new JSONObject(params);

                HashMap<String, Object> userParams = new HashMap<>();
                userParams.put("userInfo", info);
                String username = firstName.getText().toString().toLowerCase(Locale.ROOT).charAt(0) + lastName.getText().toString().toLowerCase(Locale.ROOT);
                String password = "";
                userParams.put("username", username);
                userParams.put("password", password);

                // send data:
                postData(new JSONObject(userParams));
            }
            else
                Toast.makeText(this, "Not all required fields filled.", Toast.LENGTH_LONG).show();
            startActivity(intent);
        }

    }


    private boolean isFilled()  {
        return !TextUtils.isEmpty(firstName.getText())
                && !TextUtils.isEmpty(lastName.getText())
                && !TextUtils.isEmpty(phoneNumber.getText())
                && !TextUtils.isEmpty(email.getText())
                && !TextUtils.isEmpty(dob.getText())
                && !TextUtils.isEmpty(address1.getText())
                && !TextUtils.isEmpty(city.getText())
                && !TextUtils.isEmpty(state.getText())
                && !TextUtils.isEmpty(zip.getText())
                && !TextUtils.isEmpty(ssn.getText())
                && (workerType.getSelectedItemPosition() > 0);
    }


    private void postData(JSONObject obj) {
        // send data to database:
        JsonObjectRequest req = new JsonObjectRequest(Request.Method.POST, url, obj, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                Log.i("Response", response.toString());
                Toast.makeText(getApplicationContext(), "Staff member added successfully.", Toast.LENGTH_LONG).show();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Failed to send data.");
                Log.e("Volley Error", error.getMessage());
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