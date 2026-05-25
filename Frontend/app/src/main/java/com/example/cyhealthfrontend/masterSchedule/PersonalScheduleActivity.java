package com.example.cyhealthfrontend.masterSchedule;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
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
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Personal Schedule Activity to be used by workers. Displays each Shift in a Weekly View for the
 * user, allowing them to check when and where they work for a Shift.
 *
 */
public class PersonalScheduleActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * User ID.
     */
    private int id, userInfoID;
    /**
     * Type of the user.
     */
    private String userType;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * WebSocket connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * Time Table display within this Activity.
     */
    private TimeTableView timeTableView;
    /**
     * Display for the week.
     */
    private TextView dateDisplay;
    /**
     * All schedules for this User.
     */
    private ArrayList<Schedule> allSchedules = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_schedule);

        // get User ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 0);
        userInfoID = intent.getIntExtra("userInfoID", 0);
        userType = intent.getStringExtra("userType");

        // set up time table:
        timeTableView = findViewById(R.id.timetable);
        dateDisplay = findViewById(R.id.dateDisplay);
        CalendarUtils.selectedDate = LocalDate.now();

        // set up Web Socket:
        url = Const.URL_WS_GET_SCHEDULES.replace("%s", String.valueOf(2));
        createWebSocket();
        setTableView();

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.go_forward).setOnClickListener(this);
        findViewById(R.id.go_back).setOnClickListener(this);
    }


    private void createWebSocket()  {
        URI uri = URI.create(url);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "Web Socket Connection Open.");
            }


            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.i("Message", message);
                    try {
                        JSONArray arr = new JSONArray(message);
                        for (int i = 0; i < arr.length(); ++i)  {
                            JSONObject obj = arr.getJSONObject(i);
                            JSONObject info = obj.getJSONObject("employee");

                            Log.i("User ID", String.valueOf(id));
                            Log.i("User Info ID", String.valueOf(userInfoID));
                            // look for shifts belonging to this user:
                            if (info.getInt("id") == userInfoID) {
                                // date and time:
                                JSONArray dateTime = obj.getJSONArray("startTime");
                                Time startTime = new Time(dateTime.getInt(3), dateTime.getInt(4));
                                LocalDate day = LocalDate.of(dateTime.getInt(0), dateTime.getInt(1), dateTime.getInt(2));
                                dateTime = obj.getJSONArray("endTime");
                                Time endTime = new Time(dateTime.getInt(3), dateTime.getInt(4));

                                // create the Shift:
                                Shift shift = new Shift(startTime, endTime, day, "");
                                String employee = info.getString("firstName") + " " + info.getString("lastName");

                                // create the Schedule:
                                Schedule s = new Schedule();
                                s.setShift(shift);
                                s.setDayOfWeek(day.getDayOfWeek().getValue() - 1);
                                s.setWorker(employee);
                                s.setStickerType(0);
                                allSchedules.add(s);
                                setTableView();
                            }
                        }
                    } catch (JSONException e)   {
                        Log.e("Error", e.getMessage());
                        e.printStackTrace();
                        throw new RuntimeException(e);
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
                Log.e("Error", ex.getMessage());
            }
        };
        WS.connect();
    }


    @Override
    public void onClick(View v) {
        // logout:
        if (v.getId() == R.id.logout) {
            WS.close();
            startActivity(new Intent(this, LoginActivity.class));
        }
        // return to respective home page:
        else if (v.getId() == R.id.return_home) {
            Intent intent;
            if (userType.equals("DOCTOR")) {
                intent = new Intent(this, DrMainPage.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                WS.close();
                startActivity(intent);
            }
            else if (userType.equals("RECEPTIONIST")) {
                intent = new Intent(this, ReceptionistHomeActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                WS.close();
                startActivity(intent);
            }
        }
        // next week:
        else if (v.getId() == R.id.go_forward)  {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusWeeks(1);
            setTableView();
        }
        // previous week:
        else if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusWeeks(1);
            setTableView();
        }
    }


    private void setTableView() {
        // clear the time table:
        timeTableView.removeAll();
        int i;
        ArrayList<LocalDate> days = CalendarUtils.daysInWeekArray(CalendarUtils.selectedDate);
        String text = CalendarUtils.formattedDate(days.get(1)) + " - " + CalendarUtils.formattedDate(days.get(5));
        dateDisplay.setText(text);

        ArrayList<Schedule> applicable = new ArrayList<>();

        // check for what Shifts are within the days of this week:
        for (i = 0; i < allSchedules.size(); ++i)   {
            // iterate through each day of the week:
            for (int j = 0; j < days.size(); ++j)   {
                // shift is within this week:
                if (allSchedules.get(i).getShift().getDay().equals(days.get(j))) {
                    applicable.add(allSchedules.get(i));
                    break;
                }
            }
        }

        timeTableView.add(applicable);
    }
}