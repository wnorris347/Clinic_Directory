package com.example.cyhealthfrontend.calendar;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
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
import java.util.HashMap;

public class SchedulePatientApptActivity extends AppCompatActivity implements View.OnClickListener{
    /**
     * ID of the User.
     */
    private int id;
    /**
     * EditText Views for User input.
     */
    private EditText event_name, date, time, summary, address1, address2, city, state, zip;
    /**
     * Spinners for the Appointment information.
     */
    private Spinner spinner, patientSpinner, preferredDocSpinner;
    /**
     * Name of the Activity to return to.
     */
    private String name;
    /**
     * Web Socket communication to the Server.
     */
    private WebSocketClient WS;
    /**
     * URL for the Web Socket connection with the Server.
     */
    private String WSurl = Const.URL_WS_GET_EVENTS_ARRAY;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * URL for HTTP requests made to the Server.
     */
    private String HTTPurl = Const.URL_GET_USERS;
    /**
     * ArrayList comprised of the IDs of the Doctors to choose.
     */
    private ArrayList<Integer> ids = new ArrayList<>();
    /**
     * ArrayList comprised of the IDs of Patients to choose.
     */
    private ArrayList<Integer> patientIds = new ArrayList<>();
    /**
     * ArrayList comprised of the names of Doctors to choose from.
     */
    ArrayList<String> doctors = new ArrayList<>();
    /**
     * ArrayList comprised of the names of Patients to choose from.
     */
    ArrayList<String> patients = new ArrayList<>();
    /**
     * String representation of the User type.
     */
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule_patient_appt);

        // get data:
        Intent intent = getIntent();
        name = intent.getStringExtra("name");
        id = intent.getIntExtra("id", 10);
        userType = intent.getStringExtra("userType");
        WSurl = WSurl.replace("%s", String.valueOf(id));
        createWebSocket();
        rq = Volley.newRequestQueue(this);
        getData();

        // initialize views:
        event_name = findViewById(R.id.new_event);
        date = findViewById(R.id.new_event_date);
        time = findViewById(R.id.new_event_time);
        summary = findViewById(R.id.event_summary);
        address1 = findViewById(R.id.address_1);
        address2 = findViewById(R.id.address_2);
        city = findViewById(R.id.city);
        state = findViewById(R.id.state);
        zip = findViewById(R.id.zip);

        // initialize spinners:
        spinner = findViewById(R.id.time_spinner);
        preferredDocSpinner = findViewById(R.id.preferred_doctor);
        patientSpinner = findViewById(R.id.patient);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.am_or_pm, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        ArrayAdapter<String> adapterP = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_spinner_item, patients);
        adapterP.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        patientSpinner.setAdapter(adapterP);
        ArrayAdapter<String> adapterD = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_spinner_item, doctors);
        adapterD.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        preferredDocSpinner.setAdapter(adapterD);

        // initialize buttons:
        findViewById(R.id.submit_button).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // create appointment:
        if (v.getId() == R.id.submit_button)    {
            // check if required fields have been filled:
            if (isFilled()) {
                HashMap<String, Object> params = new HashMap<>();

                // get time:
                String[] arr = time.getText().toString().split(":", 2);
                int hr = Integer.parseInt(arr[0]);
                int min = Integer.parseInt(arr[1]);
                // user selected PM:
                if (spinner.getSelectedItem().toString().equals("PM") && hr < 12)
                    hr += 12;
                // user selected AM:
                else if (spinner.getSelectedItem().toString().equals("AM") && hr == 12)
                    hr = 0;

                // get date:
                String[] arr1 = date.getText().toString().split("/", 3);
                int month = Integer.parseInt(arr1[0]);
                int day = Integer.parseInt(arr1[1]);
                int year = Integer.parseInt(arr1[2]);
                CalendarUtils.selectedDate = LocalDate.of(year, month, day);

                // create date array:
                JSONArray dArr = new JSONArray();
                try {
                    dArr.put(0, year);
                    dArr.put(1, month);
                    dArr.put(2, day);
                    params.put("date", dArr);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                // create time array:
                JSONArray tArr = new JSONArray();
                try {
                    tArr.put(0, hr);
                    tArr.put(1, min);
                    params.put("time", tArr);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                // get address:
                String address = address1.getText().toString() + ",";
                // optional address line has been filled:
                if (!TextUtils.isEmpty(address2.getText()))
                    address += ("\n" + address2.getText().toString() + ",");
                address += ( "\n" + city.getText().toString() + ", " + state.getText().toString() + " " + zip.getText().toString());

                // get attendees:
                ArrayList<Integer> attendees = new ArrayList<>();
                attendees.add(patientIds.get(patientSpinner.getSelectedItemPosition() - 1));
                attendees.add(ids.get(preferredDocSpinner.getSelectedItemPosition() - 1));

                // input parameters:
                params.put("name", event_name.getText().toString());
                params.put("location", address);
                params.put("description", summary.getText().toString());
                params.put("attendeeIds", attendees);

                // send websocket message:
                WS.send(new JSONObject(params).toString());
            }
            // no information sent:
            else
                Toast.makeText(getApplicationContext(), "No appointment created.", Toast.LENGTH_LONG).show();
            WS.close();
            // check which activity to return to:
            if (name.equals("monthly")) {
                Intent intent = new Intent(this, CalendarActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            else if (name.equals("weekly")) {
                Intent intent = new Intent(this, WeeklyViewActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            else if (name.equals("daily")) {
                Intent intent = new Intent(this, DailyViewActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
        }
    }


    private void createWebSocket()  {
        URI uri = URI.create(WSurl);
        WS = new WebSocketClient(uri)   {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "WebSocket Server Open");
            }

            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.i("Message", message);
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


    private void getData()  {
        doctors.add("Select a Doctor.");
        patients.add("Select a Patient.");
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, HTTPurl, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                Log.i("Message", response.toString());
                for (int i = 0; i < response.length(); ++i) {
                    try {
                        JSONObject obj = response.getJSONObject(i);
                        if (!obj.getString("userInfo").equals("null")) {
                            JSONObject info = obj.getJSONObject("userInfo");
                            if (info.getString("userType").equals("DOCTOR")) {
                                doctors.add(info.getString("firstName") + " " + info.getString("lastName"));
                                ids.add(obj.getInt("id"));
                            }
                            else if (info.getString("userType").equals("PATIENT"))  {
                                patients.add(info.getString("firstName") + " " + info.getString("lastName"));
                                patientIds.add(obj.getInt("id"));
                            }
                        }
                    } catch (JSONException e)   {
                        Log.e("Error", e.getMessage());
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Failed to retrieve data.");
                Log.e("Volley Error", error.getMessage());
            }
        });
        rq.add(req);
    }


    private boolean isFilled() {
        return !TextUtils.isEmpty(event_name.getText())
                && !TextUtils.isEmpty(date.getText())
                && !TextUtils.isEmpty(time.getText())
                && !TextUtils.isEmpty(address1.getText())
                && !TextUtils.isEmpty(city.getText())
                && !TextUtils.isEmpty(state.getText())
                && !TextUtils.isEmpty(zip.getText())
                && (preferredDocSpinner.getSelectedItemPosition() > 0)
                && (patientSpinner.getSelectedItemPosition() > 0);
    }
}