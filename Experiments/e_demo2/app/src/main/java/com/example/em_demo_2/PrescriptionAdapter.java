package com.example.em_demo_2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class PrescriptionAdapter extends ArrayAdapter<Prescription> {
    public PrescriptionAdapter(@NonNull Context context, int resource, @NonNull List<Prescription> prescriptionList) {
        super(context, resource, prescriptionList);
    }


    /**
     *
     * @author emmieb
     *
     * Sets up an item cell that displays Prescription information
     *
     * @param pos                       number of item on the list
     * @param convertView               item_cell
     * @param parent                    ListView to display the items in
     * @return                          item_cell populated with information
     */
    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        Prescription p = getItem(pos);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_cell, parent, false);

        TextView name = (TextView) convertView.findViewById(R.id.name);
        TextView dosage = (TextView) convertView.findViewById(R.id.dosage);
        TextView amount = (TextView) convertView.findViewById(R.id.amount);

        name.setText(p.getName());
        dosage.setText(p.getDosage() + " mg");
        amount.setText(p.getDosage() + "-day");

        return convertView;
    }
}
