package com.example.cyhealthfrontend.receptionist;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.Event;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Em Bradley-DeHaan
 */

/**
 * Notifications Fragment for the Receptionist Home Page
 * View. Will allow Receptionist to view any pending Appointment
 * requests and either confirm or deny them based on staffing
 * or provider availability.
 *
 */
public class NotificationsFragment extends Fragment {
    private View view = null;
    /**
     * ListView for this Notification Fragment.
     */
    private ListView list;
    /**
     * ArrayList comprised of all pending appointments to be approved.
     */
    private ArrayList<Event> pending = new ArrayList<>();
    /**
     * URL for communication with the Server.
     */
    private String url;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // access the view's resources:
        view = inflater.inflate(R.layout.fragment_notifications, container, false);

        // initialize the list:
        list = view.findViewById(R.id.notif_list);

        // get data for the list:
        url = Const.URL_GET_EVENTS_ARRAY;
        rq = Volley.newRequestQueue(getActivity().getApplicationContext());
        getData();
        setList();
        return view;
    }


    private void getData()  {
        pending.clear();
        JsonArrayRequest req = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                Log.i("Message", response.toString());
                try {
                    JSONArray arr = response;
                    for (int i = 0; i < arr.length(); ++i)  {
                        JSONObject obj = arr.getJSONObject(i);
                        // check if this event is still pending:
                        if (obj.getString("eventStatus").equals("PENDING")) {
                            int id = obj.getInt("id");

                            // collect name, location, and description:
                            String name = obj.getString("name");
                            String location = obj.getString("location");
                            String description = obj.getString("description");

                            // collect date and time:
                            String[] dObj = obj.getString("date").split("-", 3);
                            LocalDate date = LocalDate.of(Integer.parseInt(dObj[0]), Integer.parseInt(dObj[1]), Integer.parseInt(dObj[2]));
                            String[] tObj = obj.getString("time").split(":", 3);
                            LocalTime time = LocalTime.of(Integer.parseInt(tObj[0]), Integer.parseInt(tObj[1]), Integer.parseInt(tObj[2]));

                            // collect attendees:
                            ArrayList<UserInfo> attendees = new ArrayList<>();
                            for (int j = 0; j < obj.getJSONArray("attendees").length(); ++j)    {
                                JSONObject info = obj.getJSONArray("attendees").getJSONObject(j);
                                attendees.add(new UserInfo(info.getInt("id"), info.getString("firstName"), info.getString("lastName"), info.getString("email"), info.getString("phoneNumber"), info.getString("ssn")));
                            }
                            Event e = new Event(id, name, date, time, location, description, attendees);

                            pending.add(e);
                            setList();
                        }
                    }
                } catch (JSONException e) {
                    Log.e("JSON Error", e.getMessage());
                    e.printStackTrace();
                    throw new RuntimeException(e);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        rq.add(req);
    }


    private void setList()  {
        PendingAdapter adapter = new PendingAdapter(view.getContext(), 0, pending);
        list.setAdapter(adapter);
    }
}