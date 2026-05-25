package com.example.cyhealthfrontend.drViews;

import static android.app.PendingIntent.getActivity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.prescriptions.PrescriptionListActivity;
import com.example.cyhealthfrontend.utils.Const;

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
 * Activity where Doctors can add prescribe a new Prescription to a Patient. Utilizes the
 * HTTP POST request to send a new Prescription to the server, which can then be displayed
 * for that Patient's Prescription List. The HTTP GET request will provide the Doctor with a list
 * of all Patients in the database.
 *
 */
public class PrescriptionAddActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener  {
    /**
     * EditText Views with data to be inputted by the User.
     */
    private EditText name, dosage, amount;
    /**
     * Spinners to select values.
     */
    private Spinner unit, form;
    /**
     * URL to communicate a POST request with the Server.
     */
    private String post_url = Const.URL_POST_PRESC;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * ID of the Patient.
     */
    private int id, userInfoID, patientID;
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prescription_add);

        // initialize views:
        name = findViewById(R.id.name);
        dosage = findViewById(R.id.dosage);
        amount = findViewById(R.id.amount);
        unit = findViewById(R.id.unit);
        form = findViewById(R.id.form_spinner);

        // set adapters for spinners:
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.units, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unit.setAdapter(adapter);
        adapter = ArrayAdapter.createFromResource(this, R.array.form, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        form.setAdapter(adapter);

        // initialize buttons and spinners:
        unit.setOnItemSelectedListener(this);
        form.setOnItemSelectedListener(this);
        findViewById(R.id.submit).setOnClickListener(this);

        // get patient ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 1);
        userType = intent.getStringExtra("userType");
        patientID = intent.getIntExtra("patientID", 12);
        post_url = post_url.replace("%s", String.valueOf(patientID));
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.submit) {
            //check if required fields are filled:
            if (!TextUtils.isEmpty(name.getText())
                && !TextUtils.isEmpty(dosage.getText())
                && !TextUtils.isEmpty(amount.getText())) {
                String names = name.getText().toString();
                int dosages = Integer.parseInt(dosage.getText().toString());
                String units = unit.getSelectedItem().toString();
                String forms = form.getSelectedItem().toString();
                int amounts = Integer.parseInt(amount.getText().toString());
                String jsonDosage = dosages + units;

                Map<String, String> params = new HashMap<>();
                params.put("drug", names);
                params.put("dosage", jsonDosage);
                params.put("form", forms);
                params.put("numDoses", String.valueOf(amounts));
                params.put("needRefill", String.valueOf(false));

                postData(new JSONObject(params));
            }
            else
                Toast.makeText(getApplicationContext(), "No Prescription added.", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, DrViewPatientBasic.class);
            intent.putExtra("id", id);
            intent.putExtra("userType", userType);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("patientID", patientID);
            intent.putExtra("patientName", getIntent().getStringExtra("patientName"));
            startActivity(intent);
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        //do nothing
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {
        //do nothing
    }

    private void postData(JSONObject obj)    {
        rq = Volley.newRequestQueue(this);
        //HTTP POST request:
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, post_url, obj, new Response.Listener<JSONObject>()
        {
            @Override
            public void onResponse(JSONObject response) {
                //tell user the prescription has been added:
                Log.i("Message", "Prescription info has successfully sent.");
                Toast.makeText(getApplicationContext(), "Prescriptions updated.", Toast.LENGTH_LONG).show();
            }
        }, new Response.ErrorListener()
        {
            @Override
            public void onErrorResponse(VolleyError error)  {
                Log.e("Error", error.toString());
                Toast.makeText(getApplicationContext(), "Prescription failed to send.", Toast.LENGTH_LONG).show();
            }
        })
        {
            @Override
            public Map<String, String> getHeaders(){
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("Accept", "application/json");
                headers.put("key", "Value");
                return headers;
            }
        };
        rq.add(request);
    }
}