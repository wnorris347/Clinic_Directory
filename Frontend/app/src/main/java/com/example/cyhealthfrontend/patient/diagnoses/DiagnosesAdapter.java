package com.example.cyhealthfrontend.patient.diagnoses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.cyhealthfrontend.R;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * ArrayAdapter to be used in the Patient Diagnoses Activity. This displays each diagnoses
 *
 */
public class DiagnosesAdapter extends ArrayAdapter<Diagnosis> {
    /**
     * Constructor for a DiagnosesAdapter object.
     * @param context Application context.
     * @param resource Resource ID.
     * @param objects List comprised of Diagnoses objects.
     */
    public DiagnosesAdapter(@NonNull Context context, int resource, @NonNull List<Diagnosis> objects) {
        super(context, resource, objects);
    }


    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        Diagnosis d = getItem(pos);

        // inflate convertView
        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.diagnosis_cell, parent, false);

        // set up views:
        ((TextView) convertView.findViewById(R.id.diagnosis)).setText(d.getName());

        if (d.getComments().length() > 0)
            ((TextView) convertView.findViewById(R.id.comments)).setText(d.getComments());

        return convertView;
    }
}
