package com.example.cyhealthfrontend.notifications;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.notifications.Notification;

import java.util.List;

/**
 * @author Brianna Norman
 *
 */
/**
 * ArrayAdapter of Notifications to be used in the Notification ListView.
 *
 */
public class NotificationAdapter extends ArrayAdapter<Notification> {
    /**
     * Constructor for a PrescriptionAdapter.
     *
     * @param context Application context
     * @param resource Resource ID for a layout file
     * @param notificationList List of Notifications
     */
    public NotificationAdapter(@NonNull Context context, int resource, @NonNull List<Notification> notificationList) {
        super(context, resource, notificationList);
    }


    @Override
    public View getView(int pos, View convertView, ViewGroup parent)    {
        Notification n = getItem(pos);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_cell, parent, false);


        TextView header = convertView.findViewById(R.id.name);
        TextView msg = convertView.findViewById(R.id.dosage);

        header.setText(n.getType());
        msg.setText(n.getMessage());

        return convertView;
    }
}
