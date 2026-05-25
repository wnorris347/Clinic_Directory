package com.example.cyhealthfrontend.masterSchedule;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.CalendarUtils;
import com.example.cyhealthfrontend.utils.Const;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Master Schedule that displays all Shifts being worked at facilities under management of the
 * hospital. Only Admins have access to this View. From here; shifts can be editted, reassigned to
 * other workers, reassigned to another location, removed, or added to the Schedule.
 *
 */
public class MasterScheduleActivity extends AppCompatActivity implements View.OnClickListener   {
    /**
     * User ID
     */
    private int id, userInfoID;
    /**
     * URL for the Web Socket to connect with the Server.
     */
    private String WSurl;
    /**
     * Web Socket connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * Time Table displaying the Shifts of the currently displayed date.
     */
    private TimeTableView timeTableView;
    /**
     * Date to be displayed above the Time Table.
     */
    private TextView dateDisplay;
    /**
     * ArrayList containing all Schedules.
     */
    private ArrayList<Schedule> allSchedules = new ArrayList<>();
    /**
     * String representaiton of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_master_schedule);

        // initialize other views:
        timeTableView = findViewById(R.id.timetable);
        dateDisplay = findViewById(R.id.dateDisplay);
        CalendarUtils.selectedDate = LocalDate.now();

        // set up Time Table:
        timeTableView.setOnStickerSelectEventListener(new TimeTableView.OnStickerSelectedListener() {
            @Override
            public void OnStickerSelected(int idx, ArrayList<Schedule> schedules)   {
                //TODO: have a pop-up window containing more specifics on the selected sticker, reach goal

                // for now, do nothing
            }
        });

        // set up Web Socket:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 2);
        userType = intent.getStringExtra("userType");
        userInfoID = intent.getIntExtra("userInfoID", 0);
        WSurl = Const.URL_WS_GET_SCHEDULES.replace("%s", String.valueOf(id));
        createWebSocket();
        setTableView();

        // initialize buttons:
        findViewById(R.id.add_shift).setOnClickListener(this);
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.go_forward).setOnClickListener(this);
        findViewById(R.id.go_back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // logout:
        if (v.getId() == R.id.logout) {
            WS.close();
            startActivity(new Intent(this, LoginActivity.class));
        }
        // return to home page:
        else if (v.getId() == R.id.return_home) {
            WS.close();
            Intent intent = new Intent(this, AdminHomeActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // make changes to current schedule:
        else if (v.getId() == R.id.add_shift)    {
            WS.close();
            Intent intent = new Intent(this, AddShiftActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to the next day:
        else if (v.getId() == R.id.go_forward)  {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusDays(1);
            setTableView();
        }
        //go to the previous day:
        else if (v.getId() == R.id.go_back) {
            CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusDays(1);
            setTableView();
        }
    }

    private void createWebSocket()  {
        URI uri = URI.create(WSurl);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "Web Socket Opened Successfully");
            }

            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.i("Web Socket Message", message);
                    try {
                        JSONArray arr = new JSONArray(message);
                        for(int i = 0; i < arr.length(); ++i)   {
                            JSONObject obj = arr.getJSONObject(i);

                            // date and time:
                            JSONArray dateTime = obj.getJSONArray("startTime");
                            Time startTime = new Time(dateTime.getInt(3), dateTime.getInt(4));
                            LocalDate day = LocalDate.of(dateTime.getInt(0), dateTime.getInt(1), dateTime.getInt(2));
                            dateTime = obj.getJSONArray("endTime");
                            Time endTime = new Time(dateTime.getInt(3), dateTime.getInt(4));

                            // create the Shift:
                            Shift shift = new Shift(startTime, endTime, day, "");
                            JSONObject info = obj.getJSONObject("employee");
                            String employee = info.getString("firstName") + " " + info.getString("lastName");

                            // create the Schedule:
                            Schedule s = new Schedule();
                            s.setShift(shift);
                            s.setWorker(employee);
                            s.setStickerType(0);

                            // set up which column the sticker will be displayed in:
                            int dayOfWeek = 0;
                            Random rand = new Random();
                            if (info.getString("userType").equals("DOCTOR"))
                                dayOfWeek = rand.nextInt(2);
                            else if (info.getString("userType").equals("RECEPTIONIST"))
                                dayOfWeek = rand.nextInt(2) + 2;
                            s.setDayOfWeek(dayOfWeek);
                            allSchedules.add(s);
                            setTableView();
                        }
                    } catch (JSONException e) {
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
                    Log.i("Web Socket Closed", s);
                });
            }

            @Override
            public void onError(Exception ex) {
                Log.e("Error", "Web Socket failed to retrieve data.");
                Log.e("Web Socket Error", ex.getMessage());
            }
        };
        WS.connect();
    }

    private void setTableView()  {
        timeTableView.removeAll();
        dateDisplay.setText(CalendarUtils.monthDayFromDate(CalendarUtils.selectedDate));
        ArrayList<Schedule> applicable = new ArrayList<>();
        // check which Schedules are on the same day as the currently selected day:
        for (int i = 0; i < allSchedules.size(); ++i) {
            if (allSchedules.get(i).getShift().getDay().equals(CalendarUtils.selectedDate))
                applicable.add(allSchedules.get(i));
        }
        timeTableView.add(applicable); // test where this actually puts the schedules on the table.
    }


//    private UserInfo getData()    {
//        UserInfo info = null;
//        JsonObjectRequest req = new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
//            @Override
//            public void onResponse(JSONObject response) {
//                Log.i("Message", response.toString());
//                try {
//                    info.setFirstName(response.getString("firstName"));
//                    info.setLastName(response.getString("lastName"));
//                    info.setEmail(response.getString("email"));
//                    info.setId(response.getInt("id"));
//                    info.setPhoneNumber(response.getString("phoneNumber"));
//                } catch (JSONException e)   {
//                    Log.e("Error", e.getMessage());
//                    e.printStackTrace();
//                    throw new RuntimeException(e);
//                }
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                Log.e("Error", "Failed to retrieve data.");
//                Log.e("Volley Error", error.getMessage());
//            }
//        });
//        rq.add(req);
//        return info;
//    }
}