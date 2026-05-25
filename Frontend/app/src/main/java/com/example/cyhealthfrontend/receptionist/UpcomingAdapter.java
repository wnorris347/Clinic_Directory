package com.example.cyhealthfrontend.receptionist;

/**
 * @author Em Bradley-DeHaan
 */

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.Event;
import com.example.cyhealthfrontend.users.UserInfo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * Adapter for the Upcoming Appointments Fragment ListView. This will display all appointments that
 * have yet to be checked in for the current date.
 *
 */
public class UpcomingAdapter extends ArrayAdapter<Event> {
    /**
     * Constructor for an UpcomingAdapter object.
     * @param context Application context.
     * @param resource Resource ID.
     * @param objects List of Event objects.
     */
    public UpcomingAdapter(@NonNull Context context, int resource, @NonNull List<Event> objects) {
        super(context, resource, objects);
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent)   {
        Event e = getItem(position);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.patient_checkin_cell, parent, false);

        String name = e.getAttendees().get(0).getFirstName() + " " + e.getAttendees().get(0).getLastName();
        ((TextView) convertView.findViewById(R.id.name)).setText(name);
        ((TextView) convertView.findViewById(R.id.appt)).setText(e.getTime().toString());

        //
        convertView.findViewById(R.id.checkin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpcomingAdapter.this.remove(e);
                UpcomingAdapter.this.notifyDataSetChanged();
                Toast.makeText(getContext(), "Patient checked in!", Toast.LENGTH_LONG).show();
            }
        });

        return convertView;
    }
}
