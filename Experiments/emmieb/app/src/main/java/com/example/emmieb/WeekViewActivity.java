package com.example.emmieb;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author emmieb
 *
 * Weekly View display of a calendar. Displays 7 days at a time and shows a list
 * of events for each day.
 *
 */
public class WeekViewActivity extends AppCompatActivity implements View.OnClickListener {

    /**
     * Buttons for the Weekly View Calendar:
     */
    private Button logout;
    private Button home;
    private ImageButton back;
    private ImageButton forward;
    private FloatingActionButton add_event;
    private Button calendar;
    private Button dailyView;

    /**
     * Texts displayed:
     */
    private TextView monthYearText;
    private RecyclerView calendarRecyclerView;
    private ListView eventListView;

    /**
     * Data received from previous intents:
     */
    private String fname;
    private String lname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_week_view);

        // top tab buttons:
        logout = (Button) findViewById(R.id.logout);
        home = (Button) findViewById(R.id.return_home);
        // calendar buttons:
        back = (ImageButton) findViewById(R.id.go_back);
        forward = (ImageButton) findViewById(R.id.go_forward);
        calendar = (Button) findViewById(R.id.to_calendar);
        dailyView = (Button) findViewById(R.id.dailyView);
        add_event = (FloatingActionButton) findViewById(R.id.event_add);
        // text views:
        monthYearText = (TextView) findViewById(R.id.dateDisplay);
        eventListView = (ListView) findViewById(R.id.eventListView);
        calendarRecyclerView = (RecyclerView) findViewById(R.id.calendarRecyclerView);

        // set buttons to clickable:
        logout.setOnClickListener(this);
        home.setOnClickListener(this);
        back.setOnClickListener(this);
        forward.setOnClickListener(this);
        calendar.setOnClickListener(this);
        dailyView.setOnClickListener(this);
        add_event.setOnClickListener(this);

        // receive data from previous intents:
        Intent intent = getIntent();
        fname = intent.getStringExtra("first name");
        lname = intent.getStringExtra("last name");
    }

    @Override
    protected void onResume() {
        super.onResume();
        setEventAdapter();
    }

    @Override
    public void onClick(View v) {
        Intent intent;
        // go back 1 week:
        if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusWeeks(1);
            setWeekView();
        }
        // go forward 1 week:
        else if (v.getId() == R.id.go_forward) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusWeeks(1);
            setWeekView();
        }
        // add event:
        else if (v.getId() == R.id.event_add) {
            intent = new Intent(this, EditEventActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go to monthly calendar:
        else if (v.getId() == R.id.to_calendar) {
            intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go to daily view:
        else if (v.getId() == R.id.dailyView) {
            intent = new Intent(this, DailyCalendarActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // go to home page:
        else if (v.getId() == R.id.return_home) {
            intent = new Intent(this, MainActivity2.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
        // log out:
        else if (v.getId() == R.id.logout) {
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
    }

    private void setWeekView() {
        monthYearText.setText(CalendarUtils.monthYearFromDate(CalendarUtils.selectedDate));
        ArrayList<LocalDate> days = CalendarUtils.daysInWeekArray(CalendarUtils.selectedDate);

        CalendarAdapter adapter = new CalendarAdapter(days, this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(adapter);
        setEventAdapter();
    }

    private void setEventAdapter() {
        ArrayList<Event> dailyEvents = Event.eventsForDate(CalendarUtils.selectedDate);
        EventAdapter adapter = new EventAdapter(getApplicationContext(), dailyEvents);
        eventListView.setAdapter(adapter);
    }
}
