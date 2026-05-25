package com.example.cyhealthfrontend.masterSchedule;

import android.widget.TextView;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Class used to physically represent a Shift in the Time Table, denoted as Shift Stickers. Will
 * represent the Shift's start time, end time, and employee working the Shift.
 *
 */
public class ShiftSticker implements Serializable {
    private ArrayList<TextView> view;
    private ArrayList<Schedule> schedules;

    public ShiftSticker()    {
        this.view = new ArrayList<>();
        this.schedules = new ArrayList<>();
    }

    public void addTextView(TextView v) {
        view.add(v);
    }

    public void addSchedule(Schedule schedule)  {
        schedules.add(schedule);
    }

    public ArrayList<TextView> getViews()    {
        return view;
    }

    public ArrayList<Schedule> getSchedules()   {
        return schedules;
    }
}
