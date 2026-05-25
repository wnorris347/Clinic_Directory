package com.example.cyhealthfrontend.prescriptions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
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
 * List Adapter for the Prescription Refill Request Page. This sets up a List
 * with Radio Buttons while also displaying the information of the
 * Prescriptions the user wishes to request refills for.
 *
 */
public class RefillAdapter extends ArrayAdapter<Prescription> {
    /**
     * List of Prescriptions of this RefillAdapter.
     */
    private List<Prescription> prescList;
    /**
     * ArrayList comprised of the boolean values for each checkbox.
     */
    private ArrayList<Boolean> checked = new ArrayList<>();

    /**
     * Constructor for a RefillAdapter.
     *
     * @param context  Application context.
     * @param resource Resource ID.
     * @param objects  List of Prescriptions for this ArrayAdapter.
     */
    public RefillAdapter(@NonNull Context context, int resource, @NonNull List<Prescription> objects) {
        super(context, resource, objects);
        prescList = objects;
        setCheckedList();
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Prescription p = getItem(position);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_cell_select, null);

        // check box:
        CheckBox check = convertView.findViewById(R.id.name);
        check.setText(p.getName());
        check.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                check.setChecked(isChecked);
                checked.set(position, isChecked);
            }
        });

        // dosage:
        String d = p.getDosage() + " " + p.getUnit();
        ((TextView) convertView.findViewById(R.id.dosage)).setText(d);
        // amount:
        String a = p.getAmount() + " doses";
        ((TextView) convertView.findViewById(R.id.amount)).setText(a);

        return convertView;
    }


    /**
     * Gets the list of boolean values for each CheckBox in the adapter.
     *
     * @return
     */
    public ArrayList<Boolean> getCheckedList() {
        return checked;
    }


    private void setCheckedList() {
        if (prescList.size() > 0) {
            for (int i = 0; i < prescList.size(); ++i) {
                if (i >= checked.size())
                    checked.add(false);
            }
        }
    }
}