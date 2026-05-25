package com.example.cyhealthfrontend.notifications;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.android.volley.RequestQueue;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.utils.Const;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.util.ArrayList;

/**
 * @author normanb
 */
/**
 * Used to display notifications for a user
 */
public class NotificationActivityPage extends AppCompatActivity {
    /**
     * ListView for this Notification Fragment.
     */
    private ListView list;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * URL for communication with the Server.
     */
    private String url;
    private int id;
    private ArrayList<Notification> notificationList = new ArrayList<>();
    NotificationAdapter adapter;

    /**
     * WebSocketClient connection to the Server.
     */

    private WebSocketClient WS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_page);
        createWebSocket();
//        getData();
        setList();


    }

    private void createWebSocket() {
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        url = Const.URL_WS_GET_USER_NOTIFICATIONS.replace("%s", String.valueOf(id));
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
                        for(int i=0;i<arr.length();i++){
                            JSONObject obj = arr.getJSONObject(i);
                            String msg = obj.getString("message");
                            String header = obj.getString("type");
                            Notification n = new Notification(header, msg);
                            notificationList.add(n);
                        }

                    }   catch (JSONException e) {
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
    }



//    private void getData()  {
//        //TODO: get notifications for the Receptionist home page
//    }

    private void setList()  {
        NotificationAdapter adapter = new NotificationAdapter(getApplicationContext(), 0, notificationList);
        list.setAdapter(adapter);
    }
    }