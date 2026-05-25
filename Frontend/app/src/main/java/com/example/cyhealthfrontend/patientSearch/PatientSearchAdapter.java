package com.example.cyhealthfrontend.patientSearch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.users.UserInfo;

import java.util.List;

/**
 * @author Em Bradley-DeHaan
 *
 */
/**
 * Adapter for the Patient Search Activity ListView.
 * This inflates a view that contains every patients' full name and
 * their respective profile picture.
 *
 */
public class PatientSearchAdapter extends ArrayAdapter<UserInfo> {

    /**
     * Constructor for a PatientSearchAdapter.
     *
     * @param context Activity context.
     * @param resource Resource value.
     * @param patients ArrayList containing patient UserInfo.
     */
    public PatientSearchAdapter(@NonNull Context context, int resource, @NonNull List<UserInfo> patients)   {
        super(context, resource, patients);
    }


    /**
     * This sets up the ListView by inflating all patients extracted from the database in a simple view
     * that displays the patient's profile picture and full name.
     *
     * @param pos The position of the item within the adapter's data set.
     * @param convertView The old view to reuse, if possible.
     * @param parent The parent that this view will eventually be attached to.
     * @return Old view being reused.
     */
    @NonNull
    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        UserInfo p = getItem(pos);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.userinfo_cell, parent, false);

        String fullName = p.getFirstName() + " " + p.getLastName();
        ((TextView) convertView.findViewById(R.id.patient_name)).setText(fullName);
        //eventually collect user's profile picture, add to convertView
        return convertView;
    }
}
