package com.example.cyhealthfrontend.drViews.patientdatafragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.view.View.OnClickListener;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.Const;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

/**
 * @author normanb
 */
/**
 * A fragment displayed within the Patient View Activity for doctors.
 * Displays the basic information for the patient
 */
public class BasicPatientInfoFragment extends Fragment {
    /**
     * The TextView elements present on the page. These get set with information from a GET request
     * from our patient's table
     */
    private TextView t_bDay, t_weight, t_height, t_name;
    /**
     * String variables to be set by the GET request, then displayed to the corresponding TextView field
     */
    String s_bDay, s_weight, s_height, s_name;
    /**
     * The view of the page fragment
     */
    View inflatedView = null;

    /**
     * The request queue to send the GET request for Patient information
     */
    private RequestQueue rq;
    /**
     * The id of the user being viewed
     */
    int patientID;
    /**
     * URL for the GET request used
     */
    String reqURL;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        inflatedView = inflater.inflate(R.layout.fragment_basic_patient_info, container, false);
        t_bDay = (TextView)inflatedView.findViewById(R.id.birthDate);
        t_weight = (TextView)inflatedView.findViewById(R.id.weight);
        t_height = (TextView)inflatedView.findViewById(R.id.height);

        Intent intent = getActivity().getIntent();
        patientID = intent.getIntExtra("patientID", 1);
        rq = Volley.newRequestQueue(getActivity().getApplicationContext());

        reqURL = Const.URL_GET_PATIENT.replace("%s", String.valueOf(patientID)); //gets whole patient info
        displayPatientBasicInfo();

        t_bDay.setText("somewhere in here");

        // Inflate the layout for this fragment
        return inflatedView;
        //s_bDay = (TextView) findViewById(R.id.birthDate);
    }

    /**
     * @author normanb
     * method that will create the GET request and set the information to be displayed to the page
     */
    private void displayPatientBasicInfo(){
        JsonObjectRequest arrRequest = new JsonObjectRequest(Request.Method.GET, reqURL, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                //clear list to prevent copies
                try {
                    //get each prescription from the array:
                    //get all instance variables from the prescription:
                    JSONObject vitals = response.getJSONObject("vitals");
                    s_height = String.valueOf(vitals.getDouble("height"));
                    s_weight = String.valueOf(vitals.getDouble("weight"));
                    int bloodPressure = vitals.getInt("bloodPressure");
                    s_bDay = String.valueOf(response.getString("birthDate"));
                    if(s_bDay != "null"){
                        t_bDay.setText(s_bDay);
                    } else {
                        t_bDay.setText("Not Listed");
                    }
                    t_weight.setText(s_weight);
                    t_height.setText(s_height);

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error)    {
                Log.d("error", error.toString());
            }
        });
        rq.add(arrRequest);
    }
}
