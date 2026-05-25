package com.example.cyhealthfrontend.calendar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patient.PatientHomePageActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;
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
import java.util.ArrayList;


/**
 * @author Em Bradley-DeHaan
 * <p>
 */
/**
 * Monthly calendar that displays the dates in date cells. Events are
 * not displayed in this activity.
 */
public class CalendarActivity extends AppCompatActivity implements View.OnClickListener, CalendarAdapter.OnItemListener {
    /**
     * RecyclerView for this Calendar.
     */
    private RecyclerView calendarRecyclerView;
    /**
     * Date to Display in the TextView.
     */
    private TextView dateDisplay;
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * String representation of the User type.
     */
    private String userType;
    /**
     * WebSocketClient connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * URL to communicate with the Server.
     */
    private String url;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        Event.eventsList.clear();

        // setting initial date displayed:
        calendarRecyclerView = findViewById(R.id.calendarRecyclerView);
        dateDisplay = findViewById(R.id.monthYear);
        CalendarUtils.selectedDate = LocalDate.now();
        setMonthView();

        // get data:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 0);
        userType = intent.getStringExtra("userType");
        createWebSocket();

        // initialize buttons:
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.go_back).setOnClickListener(this);
        findViewById(R.id.go_forward).setOnClickListener(this);
        findViewById(R.id.event_add).setOnClickListener(this);
        findViewById(R.id.dailyView).setOnClickListener(this);
        findViewById(R.id.weekView).setOnClickListener(this);
    }


    /**
     * @author Em Bradley-DeHaan
     * Creates the WebSocket connection for events
     */
    private void createWebSocket() {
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

                            Event e = new Event(id, name, date, time, location, summary, null);
                            Event.eventsList.add(e);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("JSON Error", e.getMessage());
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

        WS.connect();
    }


    @Override
    public void onClick(View v) {
        // go to home page:
        if (v.getId() == R.id.return_home) {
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
        // go to week view:
        else if (v.getId() == R.id.weekView) {
            WS.close();
            Intent intent = new Intent(this, WeeklyViewActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userType", userType);
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        }
        // go to day view:
        else if (v.getId() == R.id.dailyView) {
            WS.close();
            Intent intent = new Intent(this, DailyViewActivity.class);
            intent.putExtra("userType", userType);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("id", id);
            startActivity(intent);
        }
        // add an event:
        else if (v.getId() == R.id.event_add) {
            WS.close();
            // allow receptionist to set up an appointment:
            if (userType.equals("RECEPTIONIST") || userType.equals("DOCTOR"))    {
                Intent intent = new Intent(this, SchedulePatientApptActivity.class);
                intent.putExtra("name", "monthly");
                intent.putExtra("userType", userType);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("id", id);
                startActivity(intent);
            }
            // allow patient to request an appointment:
            else if (userType.equals("PATIENT"))    {
                Intent intent = new Intent(this, EditEventActivity.class);
                intent.putExtra("name", "monthly");
                intent.putExtra("userType", userType);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("id", id);
                startActivity(intent);
            }
        }
        // go back 1 month:
        else if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusMonths(1);
            setMonthView();
        }
        // go forward 1 month:
        else if (v.getId() == R.id.go_forward) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusMonths(1);
            setMonthView();
        }
    }


    /**
     * @author Em Bradley-DeHaan
     * <p>
     * Sets the RecyclerAdapter for the Monthly Calendar ListView. Allows user
     * to scroll through various months.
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


    @Override
    public void onItemClick(int position, LocalDate date) {
        //do nothing
    }
}
