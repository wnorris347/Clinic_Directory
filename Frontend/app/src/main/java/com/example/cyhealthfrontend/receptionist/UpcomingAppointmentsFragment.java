package com.example.cyhealthfrontend.receptionist;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.Event;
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
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Fragment to display Upcoming Appointments on the Receptionist Home
 * Page Activity. Will allow the Receptionist to check in a Patient
 * upon arrival for their appointment.
 *
 */
public class UpcomingAppointmentsFragment extends Fragment {
    private View view = null;
    /**
     * ListView to display Upcoming Appointments for this Fragment.
     */
    private ListView list;
    /**
     * ArrayList containing the appointments for the current date.
     */
    private ArrayList<Event> upcomingAppts = new ArrayList<>();
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // inflate the layout for this fragment:
        view = inflater.inflate(R.layout.fragment_upcoming_appointments, container, false);

        // initialize list:
        list = view.findViewById(R.id.appt_list);

        // get data:
        url = Const.URL_GET_EVENTS_ARRAY;
        rq = Volley.newRequestQueue(getActivity().getApplicationContext());
        getData();
        setList();

        return view;
    }


    private void getData()  {
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                try {
                    JSONArray arr = response;
                    for (int i = 0; i < arr.length(); ++i) {
                        JSONObject obj = arr.getJSONObject(i);
                        Log.i("Message", obj.toString());

                        String[] dObj = obj.getString("date").split("-", 3);
                        LocalDate date = LocalDate.of(Integer.parseInt(dObj[0]), Integer.parseInt(dObj[1]), Integer.parseInt(dObj[2]));
                        String[] t = obj.getString("time").split(":", 3);
                        LocalTime time = LocalTime.of(Integer.parseInt(t[0]), Integer.parseInt(t[1]));
                        // if the date of this event matches the current date and is after the current time:
                        if (date.equals(LocalDate.now())
                            && time.isAfter(LocalTime.now())) {
                            // check if this event is approved:
                            if (obj.getString("eventStatus").equals("APPROVED")) {
                                int id = obj.getInt("id");

                                // collect name, location, and description:
                                String name = obj.getString("name");
                                String location = obj.getString("location");
                                String description = obj.getString("description");;

                                // collect attendees:
                                ArrayList<UserInfo> attendees = new ArrayList<>();
                                for (int j = 0; j < obj.getJSONArray("attendees").length(); ++j) {
                                    JSONObject info = obj.getJSONArray("attendees").getJSONObject(j);
                                    attendees.add(new UserInfo(info.getInt("id"), info.getString("firstName"), info.getString("lastName"), info.getString("email"), info.getString("phoneNumber"), info.getString("ssn")));
                                }

                                // set up appointment check in:
                                upcomingAppts.add(new Event(id, name, date, time, location, description, attendees));
                                setList();
                            }
                        }
                    }
                } catch (JSONException e) {
                    Log.e("Error", e.getMessage());
                    e.printStackTrace();
                    throw new RuntimeException(e);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i("Error", "Failed to retrieve data.");
            }
        });
        rq.add(req);
    }


    private void setList() {
        UpcomingAdapter adapter = new UpcomingAdapter(view.getContext(), 0, upcomingAppts);
        list.setAdapter(adapter);
    }
}