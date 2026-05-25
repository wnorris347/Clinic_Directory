package com.example.emmieb;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.widget.TextView;

import java.time.LocalTime;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author emmieb
 *
 * Hour Adapter class. Used for the hourly event adapter view in the daily calendar
 * view.
 *
 */
public class HourAdapter extends ArrayAdapter<HourEvent> {

    public HourAdapter(@NonNull Context context, List<HourEvent> hourEvents)    {
        super(context, 0, hourEvents);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent)    {
        HourEvent event = getItem(position);

        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.hour_cell, parent, false);

        setHour(convertView, event.getTime());
        setEvents(convertView, event.getEvents());

        return convertView;
    }

    /**
     *
     * @author emmieb
     *
     *
     *
     * @param convertView       View to convert time format
     * @param time              Time to format
     */
    private void setHour(View convertView, LocalTime time) {
        TextView timeText = convertView.findViewById(R.id.timeText);
        timeText.setText(CalendarUtils.formattedShortTime(time));
    }

    /**
     *
     * @author emmieb
     *
     *
     *
     * @param convertView       View to convert event formatting
     * @param events            Events to format
     */
    private void setEvents(View convertView, ArrayList<Event> events)   {
        TextView event1 = convertView.findViewById(R.id.event1);
        TextView event2 = convertView.findViewById(R.id.event2);
        TextView event3 = convertView.findViewById(R.id.event3);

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
     *
     * @author emmieb
     *
     * Sets an event and makes it visible in the Daily Calendar
     * Event View
     *
     * @param textView      TextView displayed Event object
     * @param event         Event object to be displayed
     */
    private void setEvent(TextView textView, Event event)   {
        textView.setText(event.getName());
        textView.setVisibility(View.VISIBLE);
    }

    /**
     *
     * @author emmieb
     *
     * Hides an event by setting the textView displaying the event
     * to be invisible.
     *
     * @param textView      TextView displaying an Event object
     */
    private void hideEvent(TextView textView)   {
        textView.setVisibility(View.INVISIBLE);
    }

}