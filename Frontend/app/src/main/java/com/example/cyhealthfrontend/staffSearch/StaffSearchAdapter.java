package com.example.cyhealthfrontend.staffSearch;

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
 */

/**
 * Adapter for the Staff Search Activity ListView. This inflates a view that
 * contains every staff member's full name and profile picture.
 */
public class StaffSearchAdapter extends ArrayAdapter<UserInfo> {
    /**
     * Constructor for a StaffSearchAdapter.
     * @param context Activity context.
     * @param resource Resource ID.
     * @param objects ArrayList containing staff UserInfo.
     */
    public StaffSearchAdapter(@NonNull Context context, int resource, @NonNull List<UserInfo> objects) {
        super(context, resource, objects);
    }

    /**
     *
     *
     * @param pos The position of the item within the adapter's data set.
     * @param convertView The old view to reuse, if possible.
     * @param parent The parent that this view will eventually be attached to.
     * @return Old View being reused.
     */
    @NonNull
    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        UserInfo s = getItem(pos);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.userinfo_cell, parent, false);

        String fullName = s.getFirstName() + " " + s.getLastName();
        ((TextView) convertView.findViewById(R.id.patient_name)).setText(fullName);

        return convertView;
    }
}
