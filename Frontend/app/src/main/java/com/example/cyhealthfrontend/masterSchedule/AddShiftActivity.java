package com.example.cyhealthfrontend.masterSchedule;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.AdapterView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.Const;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;

public class AddShiftActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    /**
     * User ID.
     */
    private int id, userInfoID;
    /**
     * ArrayList containing the names of workers that are applicable to the shift type selected.
     */
    private ArrayList<String> workers = new ArrayList<>();
    /**
     *
     */
    private ArrayList<UserInfo> users = new ArrayList<>();
    /**
     * Spinner for the location of the Shift to be added.
     */
    private Spinner location;
    /**
     * Spinner for the type of Shift to be added.
     */
    private Spinner shiftType;
    /**
     * Spinner for the starting time of the Shift.
     */
    private Spinner startTime;
    /**
     * Spinner for the ending time of the Shift.
     */
    private Spinner endTime;
    /**
     * Spinner for which worker will be assigned the Shift.
     */
    private Spinner worker;
    /**
     * Date for the Shift to be scheduled.
     */
    private EditText date;
    /**
     * URL for the WebSocket to communicate with the Server.
     */
    private String WSurl;
    /**
     * Web Socket connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * URL to make HTTP GET requests from the database.
     */
    private String HTTPurl = Const.URL_GET_USERS;
    /**
     * Volley Request Queue for HTTP Requests.
     */
    private RequestQueue rq;
    /**
     * String represenation of the User's type.
     */
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_shift);

        // startup initialization:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 2);
        userType = intent.getStringExtra("userType");
        userInfoID = intent.getIntExtra("userInfoID", 0);
        WSurl = Const.URL_WS_GET_SCHEDULES.replace("%s", String.valueOf(id));
        rq = Volley.newRequestQueue(this);
        createWebSocket();

        // set up views:
        location = findViewById(R.id.location_spinner);
        startTime = findViewById(R.id.startTime_spinner);
        endTime = findViewById(R.id.endTime_spinner);
        worker = findViewById(R.id.worker_spinner);
        shiftType = findViewById(R.id.shiftType);
        date = findViewById(R.id.date);

        // set spinner adapters:
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.time_spinner, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        startTime.setAdapter(adapter);
        endTime.setAdapter(adapter);
        adapter = ArrayAdapter.createFromResource(this, R.array.shift_type_spinner, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        shiftType.setAdapter(adapter);
        adapter = ArrayAdapter.createFromResource(this, R.array.location_spinner, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        location.setAdapter(adapter);
        workers.add("Select Worker.");
        ArrayAdapter<String> adapterW = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, workers);
        adapterW.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        worker.setAdapter(adapterW);

        // initialize spinners:
        startTime.setOnItemSelectedListener(this);
        endTime.setOnItemSelectedListener(this);
        location.setOnItemSelectedListener(this);
        shiftType.setOnItemSelectedListener(this);
        worker.setOnItemSelectedListener(this);

        // initialize buttons:
        findViewById(R.id.go_back).setOnClickListener(this);
        findViewById(R.id.create).setOnClickListener(this);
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
                Log.i("Message", message);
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
                Log.e("Error", "Failed to send data.");
                Log.e("Web Socket Error", ex.getMessage());
                Toast.makeText(getApplicationContext(), "Failed to create new Shift.", Toast.LENGTH_LONG).show();
            }
        };
        WS.connect();
    }


    private void getData(int userType)  {
        // make sure userType is valid:
        if (userType > 3)
            return;
        else if (userType == 0) {
            workers.clear();
            users.clear();
            workers.add("Select worker.");
            return;
        }

        // get users of the specified type:
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, HTTPurl, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                String type = "";
                workers.clear();
                workers.add("Select Worker.");
                users.clear();
                if (userType == 1)
                    type = "DOCTOR";
                else if (userType == 2)
                    type = "RECEPTIONIST";
                Log.i("Message", response.toString());
                try {
                    for (int i = 0; i < response.length(); ++i) {
                        JSONObject obj = response.getJSONObject(i);
                        if (!obj.getString("userInfo").equals("null")) {
                            JSONObject info = obj.getJSONObject("userInfo");
                            if (info.getString("userType").equals(type)) {
                                String fullName = info.getString("firstName") + " " + info.getString("lastName");
                                workers.add(fullName);
                                int userID = info.getInt("id");
                                String firstName = info.getString("firstName");
                                String lastName = info.getString("lastName");
                                String email = info.getString("email");
                                String phoneNumber = info.getString("phoneNumber");
                                String ssn = info.getString("ssn");
                                users.add(new UserInfo(userID, firstName, lastName, email, phoneNumber, ssn));

                                ArrayAdapter<String> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_spinner_item, workers);
                                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                                worker.setAdapter(adapter);
                            }
                        }
                    }
                } catch (JSONException e)   {
                    e.printStackTrace();
                    Log.e("Error", e.getMessage());
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Error collecting data.");
                Log.e("Volley Error", error.getMessage());
            }
        });
        rq.add(req);
    }


    @Override
    public void onClick(View v) {
        // go back to the Master Schedule
        if (v.getId() == R.id.go_back)  {
            WS.close();
            Intent intent = new Intent(this, MasterScheduleActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // create the shift if required fields are filled:
        else if (v.getId() == R.id.create)  {
            Intent intent = new Intent(this, MasterScheduleActivity.class);

            // check required fields are filled, start and end times are not equal or incompatible, and that the shift length isn't too long:
            if (isFilled()) {
                HashMap<String, Object> params = new HashMap<>();

                // send Shift object:
                String[] dateS = date.getText().toString().split("/", 3);

                // start time:
                String[] time = startTime.getSelectedItem().toString().split(" ", 2);
                int startHr = Integer.parseInt(time[0]);
                if (time[1].equals("PM") && startHr < 12)
                    startHr += 12;
                LocalDateTime start = LocalDateTime.of(Integer.parseInt(dateS[2]), Integer.parseInt(dateS[0]), Integer.parseInt(dateS[1]), startHr, 0, 0);
                params.put("startTime", start);

                // end time:
                time = endTime.getSelectedItem().toString().split(" ", 2);
                int endHr = Integer.parseInt(time[0]);
                if (time[1].equals("PM") && endHr < 12)
                    endHr += 12;

                //JSONObject end = new JSONObject(eParams);
                LocalDateTime end = LocalDateTime.of(Integer.parseInt(dateS[2]), Integer.parseInt(dateS[0]), Integer.parseInt(dateS[1]), endHr, 0, 0);
                params.put("endTime", end);

                //params.put("location", location.getSelectedItem().toString());

                // find the user ID to POST the shift of:
                params.put("employee", null);
                params.put("employeeId", users.get(worker.getSelectedItemPosition() - 1).getId());

                // send message:
                JSONObject obj = new JSONObject(params);
                Log.i("Message to Send", obj.toString());
                WS.send(obj.toString());
            }
            else
                Toast.makeText(this, "No Shift created.", Toast.LENGTH_LONG).show();
            WS.close();
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
    }

    private boolean isFilled()  {
        return !TextUtils.isEmpty(date.getText())
                && (startTime.getSelectedItemPosition() < endTime.getSelectedItemPosition())
                && (startTime.getSelectedItemPosition() > 0)
                && (endTime.getSelectedItemPosition() > 0)
                && (location.getSelectedItemPosition() > 0)
                && (shiftType.getSelectedItemPosition() > 0)
                && (worker.getSelectedItemPosition() > 0);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        if (parent.getId() == R.id.shiftType) {
            int userType = position;
            getData(userType);
        }
        // do nothing otherwise
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        //do nothing
    }
}