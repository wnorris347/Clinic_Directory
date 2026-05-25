package com.example.cyhealthfrontend.calendar;

import android.provider.CalendarContract;

import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * This class is to be implemented in the Daily View Calendar. This
 * gives the Daily Calendar Activity entries to display for events
 * of a specified date and what time they occur.
 *
 */
public class HourEvent {
    /**
     * Time of this HourEvent.
     */
    private LocalTime time;
    /**
     * ArrayList containing events
     */
    private ArrayList<Event> events;

    /**
     * @author Em Bradley-DeHaan
     *
     * Constructor for an HourEvent.
     *
     * @param time      Time of this HourEvent
     * @param events    ArrayList of events
     */
    public HourEvent(LocalTime time, ArrayList<Event> events)  {
        this.time = time;
        this.events = events;
    }

    /**
     * Gets the time for this HourEvent.
     *
     * @return Time
     */
    public LocalTime getTime()  {
        return time;
    }

    /**
     * Gets the ArrayList of events for this HourEvent.
     *
     * @return ArrayList of Event objects
     */
    public ArrayList<Event> getEvents()    {
        return events;
    }

    /**
     * Sets the events ArrayList of this HourEvent.
     *
     * @param events ArrayList of Event objects
     */
    public void setEvents(ArrayList<Event> events)  {
        this.events = events;
    }
}