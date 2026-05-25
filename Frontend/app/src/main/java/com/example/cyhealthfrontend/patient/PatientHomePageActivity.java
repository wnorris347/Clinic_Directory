package com.example.cyhealthfrontend.patient;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.CalendarActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.prescriptions.PrescriptionListActivity;
import com.example.cyhealthfrontend.receptionist.NotificationView;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Patient Home Page. Will display "alerts" for the Patient, notifying them of upcoming
 * appointments, refill request statuses, and appointment approval status updates.
 *
 */
public class PatientHomePageActivity extends AppCompatActivity implements View.OnClickListener  {
    /**
     * User ID.
     */
    private int id;
    private int userInfoID;
    /**
     * User type
     */
    private String userType;
    /**
     * URL for communicating with the Server.
     */
    private String url;
    /**
     * Web Socket connection to connect with the Server.
     */
    private WebSocketClient WS;
    /**
     * ListView displaying alerts for the Patient.
     */
    private ListView list;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_home_page);

        // initialize views:
//        list = findViewById(R.id.notifications);

        // get ID:
        Intent intent = getIntent();

        id = intent.getIntExtra("id", 0);
        userInfoID = intent.getIntExtra("userInfoID", 12);
        userType = intent.getStringExtra("userType");

        // get data:
        // some URL for notifications
        // url = Const.URL_WS_GET_NOTIFICATIONS
        //createWebSocket();

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.to_calendar).setOnClickListener(this);
//        findViewById(R.id.test_results).setOnClickListener(this);
        findViewById(R.id.prescriptions).setOnClickListener(this);
//        findViewById(R.id.medical_history).setOnClickListener(this);
//        findViewById(R.id.diagnoses).setOnClickListener(this);
        findViewById(R.id.profile).setOnClickListener(this);
        findViewById(R.id.notifications).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // logout:
        if (v.getId() == R.id.logout)   {
            startActivity(new Intent(this, LoginActivity.class));
        }
        // prescriptions:
        else if (v.getId() == R.id.prescriptions)   {
            Intent intent = new Intent(this, PrescriptionListActivity.class);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("id", id);
            intent.putExtra("user id", userInfoID);
            intent.putExtra("userType", "PATIENT");
            startActivity(intent);
        }
        // calendar:
        else if (v.getId() == R.id.to_calendar) {
            Intent intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userType", "PATIENT");
            startActivity(intent);
        }
        // profile:
        else if (v.getId() == R.id.profile) {
            //stuff
//        }
        // test results:
//        else if (v.getId() == R.id.test_results)    {
//            Intent intent = new Intent(this, TestResultsActivity.class);
//            intent.putExtra("id", id);
//            startActivity(intent);
//        }
//        // family & personal medical history:
//        else if (v.getId() == R.id.medical_history) {
//            Intent intent = new Intent(this, MedicalHistoryActivity.class);
//            intent.putExtra("id", id);
//            startActivity(intent);
//        }
//        // diagnoses:
//        else if (v.getId() == R.id.diagnoses)   {
//            Intent intent = new Intent(this, DiagnosesActivity.class);
//            intent.putExtra("id", id);
//            startActivity(intent);
        } else if (v.getId() == R.id.notifications){
            Intent intent = new Intent(this, NotificationView.class);
            intent.putExtra("id", id);
            startActivity(intent);
        }
    }


    private void createWebSocket()  {
        URI uri = URI.create(url);
        WS = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.i("Open", "Web Socket Open");
            }

            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> {
                    Log.i("Message", message);

                    //TODO: notifications ahaha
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


    private void setList()  {
        // set up adapter here
        //list.setAdapter(adapter);
    }
}