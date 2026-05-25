package com.example.cyhealthfrontend.calendar;

import com.example.cyhealthfrontend.users.UserInfo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Class for Appointment data. Each Appointment, considered an "Event," will consist of a name, date,
 * time, location, and summary.
 *
 */
public class Event {
    /**
     * ArrayList containing all events within a specified date.
     */
    public static ArrayList<Event> eventsList = new ArrayList<>();
    /**
     * ArrayList containing Users that will attend this Event.
     */
    public ArrayList<UserInfo> attendees = new ArrayList<>();
    /**
     * Specific date of occurrence for this Event.
     */
    private LocalDate date;
    /**
     * Specific time of occurrence for this Event.
     */
    private LocalTime time;
    /**
     * Name of this Event.
     */
    private String name;
    /**
     * Description of this Event.
     */
    private String summary;
    /**
     * Address of this Event.
     */
    private String location;
    /**
     * ID of this Event.
     */
    private int id;

    /**
     * @author Em Bradley-DeHaan
     *
     * Constructor for an Event.
     *
     * @param id                    Event ID
     * @param name                  Name of Event
     * @param date                  Specified date of Event
     * @param time                  Specific time of Event
     * @param location              Address of the Event in a String format
     * @param summary               Description of the Event
     */
    public Event(int id, String name, LocalDate date, LocalTime time, String location, String summary, ArrayList<UserInfo> attendees)   {
        this.id = id;
        this.name = name;
        this.date = date;
        this.time = time;
        this.location = location;
        this.summary = summary;
        this.attendees = attendees;
    }

    public Event (String name, LocalDate date, LocalTime time, String location, String summary) {
        this.name = name;
        this.date = date;
        this.time = time;
        this.location = location;
        this.summary = summary;
    }

    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Adds any existing events to the specified date's current events ArrayList
     *
     * @param date                  Date to display events for
     * @return                      Appended ArrayList of events for specified date
     */
    public static ArrayList<Event> eventsForDate(LocalDate date)    {
        ArrayList<Event> events = new ArrayList<>();

        if (eventsList == null || eventsList.size() == 0)
            return null;

        for (Event event : eventsList)  {
            if(event.getDate().equals(date))
                events.add(event);
        }

        return events;
    }

    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Adds existing events for the specified date within the specified time
     *
     * @param date                  Specified date
     * @param time                  Times throughout the day
     * @return                      Appended Event ArrayList for specific date and time block
     */
    public static ArrayList<Event> eventsForDateAndTime(LocalDate date, LocalTime time) {
        ArrayList<Event> events = new ArrayList<>();

        // sets up event cells:
        if (eventsList == null || eventsList.size() == 0)
            return null;

        for (Event event: eventsList)   {
            int eventHour = event.time.getHour();
            int cellHour = time.getHour();
            if (event.getDate().equals(date) && eventHour == cellHour)
                events.add(event);
        }

        return events;
    }

    /**
     * Gets ID of this Event.
     *
     * @return      Event ID
     */
    public int getId()  {
        return id;
    }

    /**
     * Sets the ID of this Event.
     *
     * @param id    Event ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the name of this Event.
     *
     * @return      Event name
     */
    public String getName()    {
        return name;
    }

    /**
     * Sets the name of this Event.
     *
     * @param name  Event name to set
     */
    public void setName(String name)    {
        this.name = name;
    }

    /**
     * Gets the date that this Event occurs on.
     *
     * @return      Event date
     */
    public LocalDate getDate()  {
        return date;
    }

    /**
     * Sets the date of this Event.
     *
     * @param date  Event date to set
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Gets the time that this Event occurs at.
     *
     * @return      Event time
     */
    public LocalTime getTime()  {
        return time;
    }

    /**
     * Sets the time that this Event will occur.
     *
     * @param time  Event time to set
     */
    public void setTime(LocalTime time) {
        this.time = time;
    }

    /**
     * Gets the address that this Event will occur at.
     *
     * @return      Event location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets the address that the Event will occur at.
     *
     * @param location  Event location to set
     */
    public void setLocation(String location)    {
        this.location = location;
    }

    /**
     * Gets the description of this Event.
     *
     * @return      Event description
     */
    public String getSummary()  {
        return summary;
    }

    /**
     * Sets the description of this Event.
     *
     * @param summary   Event description to set
     */
    public void setSummary(String summary)  {
        this.summary = summary;
    }


    /**
     * Gets the attendees for this Event.
     * @return
     */
    public ArrayList<UserInfo> getAttendees()   {
        return attendees;
    }
}