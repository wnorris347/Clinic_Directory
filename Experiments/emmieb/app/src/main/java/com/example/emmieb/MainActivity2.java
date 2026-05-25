package com.example.emmieb;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/**
 *
 * @author emmie
 *
 * Experiment for a home page consisting of notifications from recent
 * actiivities (i.e., appointments, test results,
 */
public class MainActivity2 extends AppCompatActivity implements View.OnClickListener{

    /**
     * Buttons used within this activity
     */
    private Button logout;
    private Button see_calendar;

    /**
     * User data for use from the database
     */
    private String fname;
    private String lname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        logout = (Button) findViewById(R.id.logout);
        see_calendar = (Button) findViewById(R.id.to_calendar);
        logout.setOnClickListener(this);
        see_calendar.setOnClickListener(this);

        Intent intent = getIntent();
        fname = intent.getStringExtra("first name");
        lname = intent.getStringExtra("last name");
        String welcome = "Hello, " + fname + "!";
        TextView txt = (TextView) findViewById(R.id.welcome);
        txt.setText(welcome);
    }

    @Override
    public void onClick(View v) {
        Intent intent;
        if (v.getId() == R.id.logout) {
            intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }
        else if (v.getId() == R.id.to_calendar) {
            intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("first name", fname);
            intent.putExtra("last name", lname);
            startActivity(intent);
        }
    }
}