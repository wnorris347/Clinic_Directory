package com.example.cyhealthfrontend.drViews;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.calendar.CalendarActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.masterSchedule.PersonalScheduleActivity;
import com.example.cyhealthfrontend.patientSearch.PatientSearchActivity;

/**
 * Current Test landing page for doctors after login
 */
public class DrMainPage extends AppCompatActivity implements View.OnClickListener {
    private int id, userInfoID;
    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dr_main_page);
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 0);
        userType = intent.getStringExtra("userType");

        findViewById(R.id.patientSearch).setOnClickListener(this);
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.personalSchedule).setOnClickListener(this);
        findViewById(R.id.to_calendar).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        // go to patient search:
        if (v.getId() == R.id.patientSearch) {
            Intent intent = new Intent(this, PatientSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // check out personal work schedule:
        else if (v.getId() == R.id.personalSchedule) {
            Intent intent = new Intent(this, PersonalScheduleActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to calendar:
        else if (v.getId() == R.id.to_calendar) {
            Intent intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // log out:
        else if (v.getId() == R.id.logout) {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
        }
    }
}