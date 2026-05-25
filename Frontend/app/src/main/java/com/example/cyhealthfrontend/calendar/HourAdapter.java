package com.example.cyhealthfrontend.calendar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.CalendarUtils;

import java.time.LocalTime;

import java.util.List;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Hour Adapter class. Used for the hourly event AdapterView in the Daily Calendar
 * view.
 *
 */
public class HourAdapter extends ArrayAdapter<HourEvent> {

    /**
     * Constructor for a HourAdapter.
     * @param context Application context.
     * @param hourEvents List of HourEvent objects.
     */
    public HourAdapter(@NonNull Context context, List<HourEvent> hourEvents)    {
        super(context, 0, hourEvents);
    }


    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent)    {
        HourEvent event = getItem(position);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.hour_cell, parent, false);

        //TODO: only set time from 8AM - 8PM
        setHour(convertView, event.getTime());
        setEvents(convertView, event.getEvents());

        return convertView;
    }

    /**
     * Creates hour blocks within the HourEvent List.
     * @param convertView View to convert time format.
     * @param time Time to format.
     */
    private void setHour(View convertView, LocalTime time) {
        TextView timeText = convertView.findViewById(R.id.timeText);
        timeText.setText(CalendarUtils.formattedShortTime(time));
    }

    /**
     * Creates event cells that occupy specific slots in the HourEvent List.
     * @param convertView View to convert event formatting
     * @param events Events to format
     */
    private void setEvents(View convertView, ArrayList<Event> events)   {
        TextView event1 = convertView.findViewById(R.id.event1);
        TextView event2 = convertView.findViewById(R.id.event2);
        TextView event3 = convertView.findViewById(R.id.event3);

        if (events == null)
            return;

        // no events:
        if (events.size() == 0) {
            hideEvent(event1);
            hideEvent(event2);
            hideEvent(event3);
        }
        // 1 event:
        else if (events.size() == 1)    {
            setEvent(event1, events.get(0));
            hideEvent(event2);
            hideEvent(event3);
        }
        // 2 events:
        else if (events.size() == 2)    {
            setEvent(event1, events.get(0));
            setEvent(event2, events.get(1));
            hideEvent(event3);
        }
        // 3 events:
        else if (events.size() == 3)    {
            setEvent(event1, events.get(0));
            setEvent(event2, events.get(1));
            setEvent(event3, events.get(2));
        }
        // more than 3 events:
        else    {
            setEvent(event1, events.get(0));
            setEvent(event2, events.get(1));
            event3.setVisibility(View.VISIBLE);
            String eventsNotShown = String.valueOf(events.size() - 2);
            eventsNotShown += " More Events";
            event3.setText(eventsNotShown);
        }

    }

    /**
     * Sets an event as visible in the Daily Calendar HourEvent List.
     * @param textView TextView displayed Event object
     * @param event Event object to be displayed
     */
    private void setEvent(TextView textView, Event event)   {
        textView.setText(event.getName());
        textView.setVisibility(View.VISIBLE);
    }

    /**
     * Sets an event as hidden in the Daily Calendar HourEvent List.
     * @param textView TextView displaying an Event object
     */
    private void hideEvent(TextView textView)   {
        textView.setVisibility(View.INVISIBLE);
    }

}