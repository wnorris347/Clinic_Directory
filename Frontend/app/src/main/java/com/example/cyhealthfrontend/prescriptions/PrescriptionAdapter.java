package com.example.cyhealthfrontend.prescriptions;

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
 * ArrayAdapter of Prescriptions to be used in the Prescription ListView.
 *
 */
public class PrescriptionAdapter extends ArrayAdapter<Prescription> {
    /**
     * Constructor for a PrescriptionAdapter.
     * @param context Application context
     * @param resource Resource ID for a layout file
     * @param prescriptionList List of Prescriptions
     */
    public PrescriptionAdapter(@NonNull Context context, int resource, @NonNull List<Prescription> prescriptionList) {
        super(context, resource, prescriptionList);
    }


    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        Prescription p = getItem(pos);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_cell, parent, false);


        TextView name = convertView.findViewById(R.id.name);
        TextView dosage = convertView.findViewById(R.id.dosage);
        TextView amount = convertView.findViewById(R.id.amount);

        name.setText(p.getName());
        dosage.setText(p.getDosage() + " " + p.getUnit());
        amount.setText(p.getAmount() + " doses");

        return convertView;
    }
}
