package com.example.emmieb;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Event {

    public static ArrayList<Event> eventsList;

    private String name;
    private LocalDate date;
    private LocalTime time;

    public Event(String name, LocalDate date, LocalTime time)   {
        this.name = name;
        this.date = date;
        this.time = time;
    }

    /**
     *
     * @author emmieb
     *
     * Adds any new events to the specified date's current events ArrayList
     *
     * @param date      date to add another event to
     * @return          appended ArrayList of events for specified date
     */
    public static ArrayList<Event> eventsForDate(LocalDate date)    {
        ArrayList<Event> events = new ArrayList<>();

        for (Event event : eventsList)  {
            if(event.getDate().equals(date))
                events.add(event);
        }

        return events;
    }

    /**
     *
     * @author emmieb
     *
     * Adds events for the specified date along with the time
     *
     * @param date          Specified date
     * @param time          Times throughout the day
     * @return
     */
    public static ArrayList<Event> eventsForDateAndTime(LocalDate date, LocalTime time) {
        ArrayList<Event> events = new ArrayList<>();

        // sets up event cells:
        for (Event event: eventsList)   {
            int eventHour = event.time.getHour();
            int cellHour = time.getHour();
            if (event.getDate().equals(date) && eventHour == cellHour)
                events.add(event);
        }

        return events;
    }

    /**
     *
     * @author emmieb
     *
     * Series of getter and setter methods for the private
     * variables unique to each Event object within a specific
     * date on the calendar.
     *
     */
    public String getName()    {
        return name;
    }

    public void setName(String name)    {
        this.name = name;
    }

    public LocalDate getDate()  {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime()  {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}