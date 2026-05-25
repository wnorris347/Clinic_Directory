package com.example.cyhealthfrontend.receptionist;

/**
 * @author Em Bradley-DeHaan
 */

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.Event;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * Adapter for the Pending Notifications Fragment ListView. This will display all appointment requests
 * that have yet to be approved by any Receptionist. A click of any event in this list will bring
 * the Receptionist to check the availability options for this appointment.
 *
 */
public class PendingAdapter extends ArrayAdapter<Event> {
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;


    /**
     * Constructor for a PendingAdapter.
     * @param context Context of the Activity.
     * @param resource Resource ID.
     * @param objects List of Objects for this ArrayAdapter.
     */
    public PendingAdapter(@NonNull Context context, int resource, @NonNull List<Event> objects) {
        super(context, resource, objects);
        rq = Volley.newRequestQueue(context);
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent)   {
        Event e = getItem(position);

        // inflate view:
        if (convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.pending_appt, parent, false);

        if (e.getAttendees().size() > 0) {
            String name = e.getAttendees().get(0).getFirstName() + " " + e.getAttendees().get(0).getLastName();
            ((TextView) convertView.findViewById(R.id.name)).setText(name);
        }

        // set up for a PUT request:
        convertView.findViewById(R.id.approve).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //submit "APPROVED" PUT request:
                HashMap<String, Object> params = new HashMap<>();
                // get other info:
                params.put("id", e.getId());
                params.put("name", e.getName());
                params.put("date", e.getDate());
                params.put("time", e.getTime());
                params.put("location", e.getLocation());
                params.put("description", e.getSummary());

                // get attendee IDs:
                ArrayList<Integer> attendees = new ArrayList<>();
                for (int i = 0; i < e.getAttendees().size(); ++i)    {
                    // put attendee ID:
                    attendees.add(e.getAttendees().get(i).getId());
                }
                params.put("attendeeIds", attendees);
                params.put("attendees", new JSONArray());

                // change event status:
                params.put("eventStatus", "APPROVED");

                postData(new JSONObject(params), e.getId());
                PendingAdapter.this.remove(e);
                PendingAdapter.this.notifyDataSetChanged();
            }
        });

        convertView.findViewById(R.id.decline).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // submit "DECLINED" PUT request:
                HashMap<String, Object> params = new HashMap<>();
                // get other info:
                params.put("id", e.getId());
                params.put("name", e.getName());
                params.put("date", e.getDate());
                params.put("time", e.getTime());
                params.put("location", e.getLocation());
                params.put("description", e.getSummary());

                // get attendee IDs:
                ArrayList<Integer> attendees = new ArrayList<>();
                for (int i = 0; i < e.getAttendees().size(); ++i)    {
                    // put attendee ID:
                    attendees.add(e.getAttendees().get(i).getId());
                }
                params.put("attendeeIds", attendees);
                params.put("attendees", new JSONArray());

                // change event status:
                params.put("eventStatus", "DENIED");

                postData(new JSONObject(params), e.getId());
                PendingAdapter.this.remove(e);
                PendingAdapter.this.notifyDataSetChanged();
            }
        });

        return convertView;
    }


    private void postData(JSONObject obj, int id)    {
        String url = Const.URL_HTTP_PUT_EVENT_APPROVAL.replace("%s", String.valueOf(id));
        Log.i("Event ID", String.valueOf(id));
        Log.i("Message to send", obj.toString());
        JsonObjectRequest req = new JsonObjectRequest(Request.Method.PUT, url, obj, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                //tell user the prescription has been added:
                Log.i("Message", "Appointment PUT request has been sent successfully.");
                Toast.makeText(getContext(), "Appointment status updated.", Toast.LENGTH_LONG).show();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", error.toString());
                Toast.makeText(getContext(), "Failed to update status.", Toast.LENGTH_LONG).show();
            }
        })
        {
            @Override
            public Map<String, String> getHeaders(){
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("Accept", "application/json");
                headers.put("key", "Value");
                return headers;
            }
        };
        rq.add(req);
    }
}
