package com.example.cyhealthfrontend.patient.medicalHistory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.cyhealthfrontend.R;

import java.util.List;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * ArrayAdapter to be used in the Medical History ListView. Will display the name of the diagnoses,
 * a list of recipients, and any additional comments for that Medical History object.
 *
 */
public class MedicalHistoryAdapter extends ArrayAdapter<MedicalHistory> {
    /**
     * Constructor for a MedicalHistoryAdapter object.
     * @param context Application context.
     * @param resource Resource ID.
     * @param objects List of MedicalHistory objects.
     */
    public MedicalHistoryAdapter(@NonNull Context context, int resource, @NonNull List<MedicalHistory> objects) {
        super(context, resource, objects);
    }


    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        MedicalHistory m = getItem(pos);

        // inflate view:
        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.history_cell, parent, false);

        // set up views:
        ((TextView) convertView.findViewById(R.id.history)).setText(m.getDiagnosis());

        String recipients = "";
        for (int i = 0; i < m.getRecipients().size(); ++i)  {
            if (i > 0)
                recipients += ", ";
            recipients += m.getRecipients().get(i);
        }
        ((TextView) convertView.findViewById(R.id.recipients)).setText(recipients);

        if (m.getComments().length() > 0)
            ((TextView) convertView.findViewById(R.id.comments)).setText(m.getComments());

        (convertView.findViewById(R.id.edit)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.edit) {
                    //TODO: allow user to edit information, might require inflating a different view
                    //convertView = LayoutInflater.from(getApplicationContext()).inflate(R.id.history_edit_cell, parent, false);

                    //
                }
            }
        });

        return convertView;
    }
}
