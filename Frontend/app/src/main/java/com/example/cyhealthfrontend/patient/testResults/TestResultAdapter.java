package com.example.cyhealthfrontend.patient.testResults;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;

import com.example.cyhealthfrontend.R;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * ArrayAdapter for use in the Patient Test Result Activity. This displays an image of the test
 * result for a patient.
 *
 */
public class TestResultAdapter extends ArrayAdapter<TestResult> {
    /**
     * Constructor for a TestResultAdapter object.
     * @param context Application context.
     * @param resource Resource ID.
     * @param objects List of TestResult objects.
     */
    public TestResultAdapter(@NonNull Context context, int resource, @NonNull List<TestResult> objects) {
        super(context, resource, objects);
    }


    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        TestResult t = getItem(pos);

        // inflate view:
        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.result_cell, parent, false);

        //TODO: set up image here

        return convertView;
    }
}
