package com.example.cyhealthfrontend.calendar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patient.PatientHomePageActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.CalendarUtils;

import com.example.cyhealthfrontend.utils.*;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * Weekly View display of a calendar. Displays 7 days at a time and shows a list
 * of events for the day selected by the user.
 *
 */
public class WeeklyViewActivity extends AppCompatActivity implements View.OnClickListener, CalendarAdapter.OnItemListener   {
    /**
     * Date of the Month and Year display TextView.
     */
    private TextView monthYearText;
    /**
     * RecyclerView for this Weekly Calendar.
     */
    private RecyclerView calendarRecyclerView;
    /**
     * ListView containing events for the date currently highlighted.
     */
    private ListView eventListView;
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * WebSocketClient connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weekly_view);
        Event.eventsList.clear();

        //text views:
        monthYearText = (TextView) findViewById(R.id.dateDisplay);
        eventListView = (ListView) findViewById(R.id.eventListView);
        calendarRecyclerView = (RecyclerView) findViewById(R.id.calendarRecyclerView);

        //set up WebSocket:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 10);
        userType = intent.getStringExtra("userType");
        userInfoID = intent.getIntExtra("userInfoID", 0);
        url = Const.URL_WS_GET_EVENTS_ARRAY.replace("%s", String.valueOf(id));
        createWebSocket();
        WS.connect();
        setWeekView();

        //initiate buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.go_back).setOnClickListener(this);
        findViewById(R.id.go_forward).setOnClickListener(this);
        findViewById(R.id.to_calendar).setOnClickListener(this);
        findViewById(R.id.dailyView).setOnClickListener(this);
        findViewById(R.id.event_add).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        // go back 1 week:
        if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusWeeks(1);
            setWeekView();
            setEventAdapter();
        }
        // go forward 1 week:
        else if (v.getId() == R.id.go_forward) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusWeeks(1);
            setWeekView();
            setEventAdapter();
        }
        // add event:
        else if (v.getId() == R.id.event_add) {
            WS.close();
            // allow receptionist to set up an appointment:
            if (userType.equals("RECEPTIONIST") || userType.equals("DOCTOR"))    {
                Intent intent = new Intent(this, SchedulePatientApptActivity.class);
                intent.putExtra("name", "weekly");
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            // allow patient to request an appointment:
            else if (userType.equals("PATIENT"))    {
                Intent intent = new Intent(this, EditEventActivity.class);
                intent.putExtra("name", "weekly");
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
        }
        // go to monthly calendar:
        else if (v.getId() == R.id.to_calendar) {
            WS.close();
            Intent intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to daily view:
        else if (v.getId() == R.id.dailyView) {
            WS.close();
            Intent intent = new Intent(this, DailyViewActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to home page:
        else if (v.getId() == R.id.return_home) {
            WS.close();
            Intent intent;
            // check which kind of home page to return to:
            if (userType.equals("RECEPTIONIST")) {
                intent = new Intent(this, ReceptionistHomeActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            else if (userType.equals("DOCTOR")) {
                intent = new Intent(this, DrMainPage.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            else if (userType.equals("PATIENT")) {
                intent = new Intent(this, PatientHomePageActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
        }
        // log out:
        else if (v.getId() == R.id.logout) {
            WS.close();
            startActivity(new Intent(this, LoginActivity.class));
        }
    }


    /**
     * @author Em Bradley-DeHaan
     *
     * Sets the week to be displayed in this view by utilizing the CalendarAdapter
     * class. Additionally, displays events for the selected date in the ListView below.
     */
    public void setWeekView() {
        monthYearText.setText(CalendarUtils.monthYearFromDate(CalendarUtils.selectedDate));
        ArrayList<LocalDate> days = CalendarUtils.daysInWeekArray(CalendarUtils.selectedDate);

        CalendarAdapter adapter = new CalendarAdapter(days, this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(adapter);
        setEventAdapter();
    }


    /**
     * @author Em Bradley-DeHaan
     *
     * Sets the Recycler Adapter for the Weekly Calendar ListView.
     */
    public void setEventAdapter() {
        ArrayList<Event> dailyEvents = Event.eventsForDate(CalendarUtils.selectedDate);
        if (dailyEvents == null)
            return;
        EventAdapter adapter = new EventAdapter(getApplicationContext(), dailyEvents);
        eventListView.setAdapter(adapter);
    }


    @Override
    public void onItemClick(int position, LocalDate date) {
        CalendarUtils.selectedDate = date;
        setWeekView();
    }


    private void createWebSocket()   {
        URI uri = URI.create(url);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "WebSocket Server Open");
            }


            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.i("Message", message);
                    try {
                        JSONArray arr = new JSONArray(message);
                        for (int i = 0; i < arr.length(); ++i) {
                            JSONObject obj = arr.getJSONObject(i);
                            int event_id = obj.getInt("id");
                            String name = obj.getString("name");
                            JSONArray jdate = obj.getJSONArray("date");
                            JSONArray jtime = obj.getJSONArray("time");
                            String location = obj.getString("location");
                            String summary = obj.getString("description");

                            LocalDate date = LocalDate.of(jdate.getInt(0), jdate.getInt(1), jdate.getInt(2));
                            LocalTime time = LocalTime.of(jtime.getInt(0), jtime.getInt(1));

                            Event e = new Event(id, name, date, time, location, summary, new ArrayList<UserInfo>());
                            Event.eventsList.add(e);
                        }
                    }   catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("Error", e.getMessage());
                    }
                });
            }


            @Override
            public void onClose(int code, String reason, boolean remote) {
                String closedBy = remote ? "server" : "local";
                runOnUiThread(() -> {
                    String s = "Closed by: " + closedBy +
                            "\nReason: " + reason;
                    Log.i("Closed", s);
                });
            }


            @Override
            public void onError(Exception ex) {
                Log.e("Error", "WebSocket Error, failed to retrieve data.");
                Log.e("WebSocket Error", ex.getMessage());
            }
        };
    }
}
