package com.example.cyhealthfrontend.masterSchedule;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Schedule class to be used for the Master Schedule Time Table View. Will be comprised
 * of a shift, the day of the week, and the worker who will be attending the shift.
 *
 */
public class Schedule {

    /**
     * Name of the worker for this Schedule.
     */
    private String worker = "";
    /**
     * Day of the week for this Schedule.
     */
    private int dayOfWeek = 0;
    /**
     * Shift being worked for this Schedule.
     */
    private Shift shift;
    /**
     * Type to determine what should be displayed on the sticker.
     */
    private int stickerType;


    /**
     * Generic constructor for a Schedule object.
     */
    public Schedule()   {
        //nothing yet
    }


    /**
     * Gets the worker for this Schedule.
     * @return
     */
    public String getWorker()   {
        return worker;
    }


    /**
     * Sets the worker of the Shift with the specified name for this Schedule.
     * @param worker Worker to work the Shift for this Schedule.
     */
    public void setWorker(String worker)    {
        this.worker = worker;
    }


    /**
     * Gets the day of the week for this Schedule.
     * @return
     */
    public int getDayOfWeek()   {
        return dayOfWeek;
    }


    /**
     * Gets the Sticker Type for this Schedule.
     * @return
     */
    public int getStickerType() {
        return stickerType;
    }


    /**
     * Sets the day of the week for this Schedule.
     * @param dayOfWeek Day of week to be set for this Schedule.
     */
    public void setDayOfWeek(int dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }


    /**
     * Gets the Shift of this Schedule.
     * @return
     */
    public Shift getShift() {
        return shift;
    }

    /**
     * Sets the Shift for this Schedule.
     * @param shift Shift to be set for this Schedule.
     */
    public void setShift(Shift shift)   {
        this.shift = shift;
    }


    /**
     * Sets the Sticker Type for this Schedule.
     * @param stickerType Sticker Type to be set.
     */
    public void setStickerType(int stickerType) {
        this.stickerType = stickerType;
    }
}
