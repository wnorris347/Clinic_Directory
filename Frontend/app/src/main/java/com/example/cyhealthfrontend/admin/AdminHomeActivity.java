package com.example.cyhealthfrontend.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.calendar.CalendarActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.masterSchedule.MasterScheduleActivity;
import com.example.cyhealthfrontend.masterSchedule.PersonalScheduleActivity;
import com.example.cyhealthfrontend.patientSearch.PatientSearchActivity;
import com.example.cyhealthfrontend.staffSearch.StaffSearchActivity;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Home Page Activity for the Admin Views. Upon an Admin logging in to the server, they are
 * directed to their respective home page. This allows an Admin user to access the
 * master schedule, staff directory, patient directory, and their personal schedule.
 *
 */
public class AdminHomeActivity extends AppCompatActivity implements View.OnClickListener    {
    /**
     * User ID
     */
    private int id, userInfoID;
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        // retrieve user ID
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 2);
        userType = intent.getStringExtra("userType");
        userInfoID = intent.getIntExtra("userInfoID", 0);

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.profile).setOnClickListener(this);
        findViewById(R.id.staffDirectory).setOnClickListener(this);
        findViewById(R.id.masterSchedule).setOnClickListener(this);
//        findViewById(R.id.personalCalendar).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // logout:
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        // go to profile:
//        else if (v.getId() == R.id.profile) {
//            //still need to create profile page
//        }
        // go to staff directory:
        else if (v.getId() == R.id.staffDirectory)   {
            Intent intent = new Intent(this, StaffSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to master schedule:
        else if (v.getId() == R.id.masterSchedule)  {
            Intent intent = new Intent(this, MasterScheduleActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // go to personal calendar:
//        else if (v.getId() == R.id.personalCalendar)    {
//            Intent intent = new Intent(this, PersonalScheduleActivity.class);
//            intent.putExtra("id", id);
//            intent.putExtra("userInfoID", userInfoID);
//            intent.putExtra("userType", userType);
//            startActivity(intent);
//        }
    }
}