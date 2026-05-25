package com.example.cyhealthfrontend.drViews.patientdatafragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.PrescriptionAddActivity;
import com.example.cyhealthfrontend.prescriptions.Prescription;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

/**
 * @author normanb
 * A fragment displayed within the Patient View Activity for doctors.
 * Displays the medical information for the patient
 */
public class MedicalPatientInfoFragment extends Fragment {
    /**
     * TextViews on the medical page to display patient information
     */
    private TextView t_prescriptions, t_diagnoses, t_allergies;
    /**
     * Strings that will hold medical patient information from the GET request
     */
    String s_prescriptions, s_diagnoses, s_allergies;
    View inflatedView = null;
    /**
     * id of the user who's information is being displayed
     */
    int id, userInfoID, patientID;
    /**
     * URL to communicate with the Server.
     */
    private String presc_url;
    /**
     * The request queue for the GET request to be added to
     */
    private RequestQueue rq;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Intent intent = getActivity().getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 1);
        patientID = intent.getIntExtra("patientID", 1);
        presc_url = Const.URL_GET_USER_PRESCS_ARRAY.replace("%s", String.valueOf(patientID));

        inflatedView = inflater.inflate(R.layout.fragment_medical_patient_info, container, false);
        t_prescriptions = (TextView) inflatedView.findViewById(R.id.prescriptions);
        t_diagnoses = (TextView) inflatedView.findViewById(R.id.diagnoses);
        t_allergies = (TextView) inflatedView.findViewById(R.id.allergies);

        medicalInfoRetriever();

        inflatedView.findViewById(R.id.add_presc).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), PrescriptionAddActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userType", getActivity().getIntent().getStringExtra("userType"));
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("patientID", patientID); //patient ID is accurate here, doesn't pass right to Prescription add activity
                intent.putExtra("patientName", getActivity().getIntent().getStringExtra("patientName"));
                startActivity(intent);
            }
        });

        // Inflate the layout for this fragment
        return inflatedView;
    }

    /**
     * @author normanb
     */
    /**
     * adds a GET request to the queue for the patient's medical information.
     * Also displays this information to the page
     */
    private void medicalInfoRetriever() {
        rq = Volley.newRequestQueue(getActivity().getApplicationContext());
        JsonArrayRequest pReq = new JsonArrayRequest(Request.Method.GET, presc_url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                //clear list to prevent copies
                for (int i = 0; i < response.length(); ++i) {
                    try {
                        //get each prescription from the array:
                        //get all instance variables from the prescription:
                        JSONObject obj = response.getJSONObject(i);
                        String d_name = obj.getString("drug");
                        s_prescriptions = t_prescriptions.getText().toString();
                        t_prescriptions.setText(s_prescriptions + "\n"+d_name);


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                Toast.makeText(getApplicationContext(), "Failed to get data...", Toast.LENGTH_SHORT).show();
            }
        });
        rq.add(pReq);

    }
}

