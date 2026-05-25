package com.example.emmieb;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;

/**
 *
 * @author emmieb
 *
 * Activity made for daily calendar view. The purpose of this Activity
 * is to display events for the specific day clicked by the user.
 *
 */
public class DailyCalendarActivity extends AppCompatActivity implements View.OnClickListener    {

    /**
     * Views to be displayed in the Daily Calendar:
     */
    private TextView monthDayText;
    private TextView dayOfWeek;
    private ListView hourListView;

    /**
     * Buttons for use in Daily Calendar View:
     */
    private ImageButton back;
    private ImageButton forward;
    private Button home;
    private Button logout;
    private Button weekView;
    private Button to_calendar;
    private FloatingActionButton add_event;

    /**
     * Information to be passed within screens:
     */
    private String fname;
    private String lname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_calendar);

        monthDayText = (TextView) findViewById(R.id.monthDayText);
        dayOfWeek = (TextView) findViewById(R.id.dayOfWeek);
        hourListView = (ListView) findViewById(R.id.hourListView);

        forward = (ImageButton) findViewById(R.id.go_forward);
        back = (ImageButton) findViewById(R.id.go_back);
        logout = (Button) findViewById(R.id.logout);
        home = (Button) findViewById(R.id.return_home);
        weekView = (Button) findViewById(R.id.weekView);
        to_calendar = (Button) findViewById(R.id.to_calendar);
        add_event = (FloatingActionButton) findViewById(R.id.event_add);

        // information to be received from previous intent(s):
        Intent intent = getIntent();
        fname = intent.getStringExtra("first name");
        lname = intent.getStringExtra("last name");

        setDayView();
    }

    @Override
    protected void onResume()   {
        super.onResume();
        setDayView();
    }

    /**
     *
     * @author emmieb
     *
     * Sets the screen to a Daily Calendar View with a RecyclerView; Only displays
     * limited information.
     *
     */
    private void setDayView()   {
        monthDayText.setText(CalendarUtils.monthDayFromDate(CalendarUtils.selectedDate));
        String dayOfWeekStr = CalendarUtils.selectedDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.getDefault());
        dayOfWeek.setText(dayOfWeekStr);
        setHourAdapter();
    }

    /**
     *
     * @author emmieb
     *
     * Sets Adapter for the ListView.
     *
     */
    private void setHourAdapter()   {
        HourAdapter hourAdapter = new HourAdapter(getApplicationContext(), hourEventList());
        hourListView.setAdapter(hourAdapter);
    }

    /**
     *
     * @author emmieb
     *
     * Lists all events in hour cells
     *
     * @return
     */
    private ArrayList<HourEvent> hourEventList()    {
        ArrayList<HourEvent> list = new ArrayList<>();

        for (int hour = 0; hour < 24; hour++)   {
            LocalTime time = LocalTime.of(hour, 0);
            ArrayList<Event> events = Event.eventsForDateAndTime(CalendarUtils.selectedDate, time);
            HourEvent hourEvent = new HourEvent(time, events);
            list.add(hourEvent);
        }
        return list;
    }

    @Override
    public void onClick(View v) {
        // next day:
        if (v.getId() == R.id.go_forward) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusDays(1);
            setDayView();
        }
        // previous day:
        else if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusDays(1);
            setDayView();
        }
        // add new activity:
        else if (v.getId() == R.id.event_add)   {
            Intent intent = new Intent(this, EditEventActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
        }
        // go to week view:
        else if (v.getId() == R.id.weekView)    {
            Intent intent = new Intent(this, WeekViewActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go back to month view:
        else if (v.getId() == R.id.to_calendar) {
            Intent intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go to home page:
        else if (v.getId() == R.id.return_home) {
            Intent intent = new Intent(this, MainActivity2.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // log out:
        else if (v.getId() == R.id.logout)  {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
    }
}