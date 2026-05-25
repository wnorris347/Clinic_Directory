package com.example.emmieb;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.time.LocalDate;
import java.util.ArrayList;


/**
 *
 * @author emmieb
 *
 * Experiment for an events calendar that will be utilized later
 * in the CyHealth app for requesting, setting, and getting appointments.
 * Displays only 1 month at a time, user can scroll through their calendar
 * and check on events under each day.
 *
 */
public class CalendarActivity extends AppCompatActivity implements View.OnClickListener, CalendarAdapter.OnItemListener    {

    /**
     * Buttons to be used:
     */
    private Button return_home;
    private Button logout_button;
    private ImageButton back;
    private ImageButton forward;
    private Button dailyView;
    private Button weekView;
    private FloatingActionButton fab;

    /**
     * Variables received by Intent from previous Activity;
     * mainly for use to communicate with database.
     */
    private String fname;
    private String lname;

    /**
     * Limited view that displays one month at a time.
     */
    private RecyclerView calendarRecyclerView;

    /**
     * Month and year to be displayed above the calendar:
     */
    private TextView dateDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        // setting initial date displayed:
        calendarRecyclerView = findViewById(R.id.calendarRecyclerView);
        dateDisplay = findViewById(R.id.monthYear);
        CalendarUtils.selectedDate = LocalDate.now();
        setMonthView();

        // tabs at the top:
        return_home = (Button) findViewById(R.id.return_home);
        logout_button = (Button) findViewById(R.id.logout);
        // buttons for the calendar:
        back = (ImageButton) findViewById(R.id.go_back);
        forward = (ImageButton) findViewById(R.id.go_forward);
        fab = (FloatingActionButton) findViewById(R.id.event_add);
        dailyView = (Button) findViewById(R.id.dailyView);
        weekView = (Button) findViewById(R.id.weekView);
        // make buttons clickable:
        return_home.setOnClickListener(this);
        logout_button.setOnClickListener(this);
        back.setOnClickListener(this);
        forward.setOnClickListener(this);
        fab.setOnClickListener(this);
        dailyView.setOnClickListener(this);
        weekView.setOnClickListener(this);

        // collecting data from previous activity:
        Intent intent = getIntent();
        fname = intent.getStringExtra("first name");
        lname = intent.getStringExtra("last name");
        //TODO: eventually communicate with database and display user-specific data
    }

    @Override
    public void onClick(View v) {
        Intent intent;
        // go to home page:
        if (v.getId() == R.id.return_home)  {
            intent = new Intent(this, MainActivity2.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // log out:
        else if (v.getId() == R.id.logout)   {
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
        // go to week view:
        else if (v.getId() == R.id.weekView)    {
            intent = new Intent(this, WeekViewActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go to day view:
        else if (v.getId() == R.id.dailyView)   {
            intent = new Intent(this, DailyCalendarActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // add an event:
        else if (v.getId() == R.id.event_add)   {
            intent = new Intent(this, EditEventActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go back 1 month:
        else if (v.getId() == R.id.go_back)    {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusMonths(1);
            setMonthView();
        }
        // go forward 1 month:
        else if (v.getId() == R.id.go_forward)  {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusMonths(1);
            setMonthView();
        }
    }

    /**
     *
     * @author emmieb
     *
     * After clicking an item displayed in the Calendar, displays the date
     * @param position          Position of cursor
     * @param date             Specified day of the month at that position
     */
    @Override
    public void onItemClick(int position, LocalDate date) {

    }

    /**
     * @author emmieb
     *
     * Sets month to be displayed at the top of Calendar
     */
    private void setMonthView() {
        dateDisplay.setText(CalendarUtils.monthYearFromDate(CalendarUtils.selectedDate));
        ArrayList<LocalDate> daysInMonth = CalendarUtils.daysInMonthArray(CalendarUtils.selectedDate);

        // set up of calendar to be displayed:
        CalendarAdapter calendarAdapter = new CalendarAdapter(daysInMonth, this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(calendarAdapter);
    }

//    private void setEventAdapter()  {
//        ArrayList<Event> dailyEvents = Event.eventsForDate(CalendarUtils.selectedDate);
//        EventAdapter eventAdapter = new EventAdapter(getApplicationContext(), dailyEvents);
//        //eventListView.setAdapter(eventAdapter);
//    }
}