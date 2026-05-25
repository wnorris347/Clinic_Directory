package com.example.emmieb;

import android.provider.CalendarContract;

import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author emmieb
 *
 * This class is to be implemented in the Daily View Calendar. This
 * gives the Daily Calendar Activity entries to display for events
 * of a specified date and what time they occur.
 *
 */
public class HourEvent {

    private LocalTime time;
    private ArrayList<Event> events;

    public HourEvent(LocalTime time, ArrayList<Event> events)  {
        this.time = time;
        this.events = events;
    }

    /**
     *
     * @author emmieb
     *
     * Returns the time for this hour event
     *
     * @return LocalTime variable, time, for this hour event
     */
    public LocalTime getTime()  {
        return time;
    }

    /**
     *
     * @author emmieb
     *
     * Returns the ArrayList of events for this hour event
     *
     * @return ArrayList of Event objects, events, for this hour event
     */
    public ArrayList<Event> getEvents()    {
        return events;
    }

    /**
     *
     * @author emmieb
     *
     * Sets the events ArrayList of this hour event object
     *
     * @param events        Event ArrayList
     */
    public void setEvents(ArrayList<Event> events)  {
        this.events = events;
    }
}