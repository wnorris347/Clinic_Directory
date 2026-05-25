package com.example.cyhealthfrontend.calendar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.CalendarUtils;

import java.util.List;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * EventAdapter class for the Calendar Views. This ArrayAdapter will be utilized in
 * a RecyclerView, where it will only display a limited number of Events. Events displayed are
 * only relevant to the date currently selected.
 *
 */
public class EventAdapter extends ArrayAdapter<Event> {
    /**
     * Constructor for an Event Adapter.
     * @param context Application context.
     * @param events List of Event objects.
     */
    public EventAdapter(@NonNull Context context, List<Event> events)   {
        super(context, 0, events);
    }


    @NonNull
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent)    {
        Event event = getItem(position);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.event_cell, parent, false);

        TextView eventCellText = convertView.findViewById(R.id.eventCellText);

        String eventTitle = event.getName() + " " + CalendarUtils.formattedTime(event.getTime());
        eventCellText.setText(eventTitle);
        return convertView;
    }
}