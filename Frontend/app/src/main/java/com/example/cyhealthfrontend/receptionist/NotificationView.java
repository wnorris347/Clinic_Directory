package com.example.cyhealthfrontend.receptionist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.TextView;

import com.android.volley.RequestQueue;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.notifications.Notification;
import com.example.cyhealthfrontend.notifications.NotificationAdapter;
import com.example.cyhealthfrontend.utils.Const;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.util.ArrayList;

public class NotificationView extends AppCompatActivity {
    /**
     * ListView for this Notification Fragment.
     */
    private ListView list;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;

    private String notifsList;
    /**
     * URL for communication with the Server.
     */
    private String url;
    private TextView t_notifsDispl;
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
        t_notifsDispl = (TextView)findViewById(R.id.notifDispl);
        createWebSocket();
        WS.connect();
        WS.close();
//        getData();
        //setList();

    }

    private void createWebSocket() {
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        url = Const.URL_WS_GET_USER_NOTIFICATIONS.replace("%s", String.valueOf(id));
       //
        URI uri = URI.create(url);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "WebSocket Server Open");
            }


            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    try {
                        Log.i("Message", message);
                        JSONArray arr = new JSONArray(message);
                        for(int i=0;i<=arr.length()-1;i++){
                            JSONObject obj = arr.getJSONObject(i);
                            String msg = obj.getString("message");
                            String header = obj.getString("type");
                            Notification n = new Notification(header, msg);
                            notificationList.add(n);
                            if(i == 0){
                                t_notifsDispl.setText(msg);
                            } else {
                                notifsList = t_notifsDispl.getText().toString();
                                t_notifsDispl.setText(notifsList + "\n" + msg);
                            }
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
        for(int i = 0; i<notificationList.size(); i++){
            notifsList = t_notifsDispl.getText().toString();
            t_notifsDispl.setText(notifsList + "\n"+notificationList.get(i).getMessage());
        }

//        NotificationAdapter adapter = new NotificationAdapter(getApplicationContext(), 1, notificationList);
//        list.setAdapter(adapter);
    }
}