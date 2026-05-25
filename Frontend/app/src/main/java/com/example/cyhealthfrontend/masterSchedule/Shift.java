package com.example.cyhealthfrontend.masterSchedule;

import java.time.LocalDate;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Shift object to be used in the Master Schedule time table. Each shift will be displayed
 * and cover the specified start and end times for a specific day. A location will be provided,
 * which will consist of the name of the branch/building they will be working at.
 *
 */
public class Shift {

    /**
     * Starting Time of this Shift.
     */
    private Time start;
    /**
     * Ending Time of this Shift.
     */
    private Time end;
    /**
     * Specified date of this Shift.
     */
    private LocalDate day;
    /**
     * Specified location of this Shift.
     */
    private String location;


    /**
     * Constructor for a Shift object.
     * @param start Starting Time of this Shift.
     * @param end Ending Time of this Shift.
     * @param day Date of this Shift.
     * @param location Location of this Shift.
     */
    public Shift(Time start, Time end, LocalDate day, String location)   {
        this.start = start;
        this.end = end;
        this.day = day;
        this.location = location;
    }


    /**
     * Gets the starting Time of this Shift.
     * @return
     */
    public Time getStartTime()  {
        return start;
    }


    /**
     * Gets the end Time of this Shift.
     * @return
     */
    public Time getEndTime()    {
        return end;
    }


    /**
     * Gets the date of this Shift.
     * @return
     */
    public LocalDate getDay()   {
        return day;
    }


    /**
     * Gets the location of this Shift.
     * @return
     */
    public String getLocation() {
        return location;
    }


    /**
     * Sets the starting Time of this Shift to the specified Time.
     * @param start Starting Time to assign to this Shift.
     */
    public void setStart(Time start)    {
        this.start = start;
    }


    /**
     * Sets the ending Time of this Shift to the specified Time.
     * @param end Ending Time to assign to this Shift.
     */
    public void setEnd(Time end)    {
        this.end = end;
    }


    /**
     * Sets the date of this Shift to the specified day.
     * @param day Day to assign to this Shift.
     */
    public void setDay(LocalDate day)   {
        this.day = day;
    }


    /**
     * Sets the location of this Shift to the specified location.
     * @param location Location to assign to this Shift.
     */
    public void setLocation(String location)    {
        this.location = location;
    }
}
