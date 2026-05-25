package com.example.cyhealthfrontend.drViews.patientdatafragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;

/**
 * @author normanb
 */
/**
 * A fragment displayed within the Patient View Activity for doctors.
 * Displays the lab results information for the patient
 */
public class LabResultsPatientInfoFragment extends Fragment {
    private TextView t_bDay, t_sex, t_weight, t_height;
    String s_bDay, s_sex, s_weight, s_height;
    View inflatedView = null;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        inflatedView = inflater.inflate(R.layout.fragment_medical_patient_info, container, false);


        // Inflate the layout for this fragment
        return inflatedView;
    }
}