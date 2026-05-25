package com.example.cyhealthfrontend.masterSchedule;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Time class to be used when scheduling Shifts. Comprised of a designated hour and
 * minute, which is used for defining the starting and ending times of a Shift to be
 * displayed in the Master Schedule.
 *
 */
public class Time {
    /**
     * Hour of this Time.
     */
    private int hr;
    /**
     * Minute of this Time.
     */
    private int min;


    /**
     * Constructor for a Time slot.
     * @param hr Specified hour of this Time object.
     * @param min Specified minute of this Time object.
     */
    public Time(int hr, int min)    {
        this.hr = hr;
        this.min = min;
    }


    /**
     * Gets the hour of this Time slot.
     * @return
     */
    public int getHour()    {
        return hr;
    }


    /**
     * Gets the minute of this Time slot.
     * @return
     */
    public int getMinute()  {
        return min;
    }


    /**
     * Sets the hour of this Time slot to the specified hour.
     * @param hr Hour to be set for this Time.
     */
    public void setHour(int hr) {
        this.hr = hr;
    }


    /**
     * Sets the minute of this Time slot to the specified minute.
     * @param min Minute to be set for this Time.
     */
    public void setMinute(int min)  {
        this.min = min;
    }


    @Override
    public String toString()    {
        return String.valueOf(getHour()) + ":" + String.valueOf(getMinute());
    }
}
