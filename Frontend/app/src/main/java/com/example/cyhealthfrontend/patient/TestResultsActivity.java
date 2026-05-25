package com.example.cyhealthfrontend.patient;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.patient.testResults.TestResult;
import com.example.cyhealthfrontend.patient.testResults.TestResultAdapter;
import com.example.cyhealthfrontend.utils.Const;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * This activity displays the Patient's test results in images. Each test result will display the
 * type of test, the date taken, and result.
 *
 */
public class TestResultsActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * User ID.
     */
    private int id;
    /**
     * URL to communicate with the Server.
     */
    private String url;
    /**
     * Web Socket connection to the Server.
     */
    private WebSocketClient WS;
    /**
     * ListView displaying test results of the User.
     */
    private ListView list;
    /**
     * ArrayList containing all Test Results for this Patient.
     */
    private ArrayList<TestResult> results;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_results);

        // initialize views:
        list = findViewById(R.id.test_result_list);

        // get user ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 0);

        // get data:
        //TODO: make sure this URL is real
        url = Const.URL_WS_GET_TEST_RESULTS.replace("%s", String.valueOf(id));
        createWebSocket();
        setList();

        // initialize buttons:
        findViewById(R.id.return_home).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        // return to home:
        if (v.getId() == R.id.return_home)  {
            WS.close();
            Intent intent = new Intent(this, PatientHomePageActivity.class);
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
                    //TODO: receive test results

                    //results.add(new TestResult());
                    setList();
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
        TestResultAdapter adapter = new TestResultAdapter(getApplicationContext(), 0, results);
        list.setAdapter(adapter);
    }
}