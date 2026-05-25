package com.example.cyhealthfrontend.calendar;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patient.PatientHomePageActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.CalendarUtils;
import com.example.cyhealthfrontend.utils.Const;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;

/**
 *
 * @author Em Bradley-DeHaan
 */
/**
 * Activity made for daily calendar view. The purpose of this Activity
 * is to display events for the specific day scrolled to by the user.
 *
 */
public class DailyViewActivity extends AppCompatActivity implements View.OnClickListener, CalendarAdapter.OnItemListener    {
    /**
     * TextView displaying the Month and Day currently scrolled on.
     */
    private TextView monthDayText;
    /**
     * TextView displaying the day of the week this date is on.
     */
    private TextView dayOfWeek;
    /**
     * ListView that displays all hours throughout this day.
     */
    private ListView hourListView;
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
        setContentView(R.layout.activity_daily_view);
        Event.eventsList.clear();

        // text views:
        monthDayText = findViewById(R.id.monthDayText);
        dayOfWeek = findViewById(R.id.dayOfWeek);
        hourListView = findViewById(R.id.hourListView);

        // establish WebSocket connection:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 0);
        userType = intent.getStringExtra("userType");
        createWebSocket();
        WS.connect();
        setDayView();

        //initiate buttons:
        findViewById(R.id.go_forward).setOnClickListener(this);
        findViewById(R.id.go_back).setOnClickListener(this);
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.weekView).setOnClickListener(this);
        findViewById(R.id.to_calendar).setOnClickListener(this);
        findViewById(R.id.event_add).setOnClickListener(this);
    }

    private void createWebSocket()  {
        url = Const.URL_WS_GET_EVENTS_ARRAY.replace("%s", String.valueOf(id));
        URI uri = URI.create(url);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "WebSocket Server Open");
            }


            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.d("Message", message);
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
                            setDayView();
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


    @Override
    protected void onResume()   {
        super.onResume();
        setDayView();
    }


    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Sets the screen to a Daily Calendar View with a RecyclerView; Only displays
     * information relevant to that specified date.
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
     * @author Em Bradley-DeHaan
     *
     * Sets RecyclerAdapter for the Hourly ListView.
     *
     */
    private void setHourAdapter()   {
        HourAdapter hourAdapter = new HourAdapter(getApplicationContext(), hourEventList());
        hourListView.setAdapter(hourAdapter);
    }


    /**
     *
     * @author Em Bradley-DeHaan
     *
     * Lists all events in hour cells
     *
     * @return              Filled in ListView with hour cells to display events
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
            WS.close();
            // allow receptionist to set up an appointment:
            if (userType.equals("RECEPTIONIST") || userType.equals("DOCTOR"))    {
                Intent intent = new Intent(this, SchedulePatientApptActivity.class);
                intent.putExtra("name", "daily");
                intent.putExtra("userType", userType);
                intent.putExtra("id", id);
                startActivity(intent);
            }
            // allow patient to request an appointment:
            else if (userType.equals("PATIENT"))    {
                Intent intent = new Intent(this, EditEventActivity.class);
                intent.putExtra("name", "daily");
                intent.putExtra("userType", userType);
                intent.putExtra("id", id);
                startActivity(intent);
            }
        }
        // go to week view:
        else if (v.getId() == R.id.weekView) {
            WS.close();
            Intent intent = new Intent(this, WeeklyViewActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go back to month view:
        else if (v.getId() == R.id.to_calendar) {
            WS.close();
            Intent intent = new Intent(this, CalendarActivity.class);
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

    @Override
    public void onItemClick(int position, LocalDate date) {
        //do nothing
    }
}