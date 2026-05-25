package com.example.cyhealthfrontend.receptionist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.cyhealthfrontend.calendar.CalendarActivity;
import com.example.cyhealthfrontend.masterSchedule.PersonalScheduleActivity;
import com.example.cyhealthfrontend.patientSearch.PatientSearchActivity;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.google.android.material.tabs.TabLayout;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Home page for the Receptionist. Provides a ListView below containing two
 * fragments, one displaying upcoming appointments and one displaying
 * appointment requests.
 *
 */
public class ReceptionistHomeActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * IDs for the Receptionist.
     */
    private int id, userInfoID;
    /**
     * ViewPager2 for the Fragment views.
     */
    private ViewPager2 viewPager2;
    /**
     * Adapter for the Fragments in the ViewPager2.
     */
    private HomePagerAdapter pagerAdapter;
    /**
     * TabLayout to select which Fragment to display on the ViewPager2.
     */
    private TabLayout tabLayout;
    /**
     * String representation of this UserType.
     */
    private String userType = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receptionist_home_page);

        // get ID:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 26);
        userInfoID = intent.getIntExtra("userInfoID", 25);
        userType = intent.getStringExtra("userType");

        // set up data:
        pagerInit();

        //initiate buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.to_calendar).setOnClickListener(this);
        findViewById(R.id.profile).setOnClickListener(this);
        findViewById(R.id.patient_add).setOnClickListener(this);
        findViewById(R.id.patient_search).setOnClickListener(this);
        findViewById(R.id.personalSchedule).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        //log out:
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        //go to monthly calendar:
        else if (v.getId() == R.id.to_calendar) {
            Intent intent = new Intent(this, CalendarActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        //go to patient search directory:
        else if (v.getId() == R.id.patient_search)  {
            Intent intent = new Intent(this, PatientSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        //go to personal profile:
        else if (v.getId() == R.id.profile) {
            //stuff
        }
        //create new patient profile:
        else if (v.getId() == R.id.patient_add) {
            Intent intent = new Intent(this, PatientAddActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        else if (v.getId() == R.id.personalSchedule)    {
            Intent intent = new Intent(this, PersonalScheduleActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
    }


    private void pagerInit()    {
        viewPager2 = findViewById(R.id.viewpager);
        tabLayout = findViewById(R.id.tablayout);

        tabLayout.addTab(tabLayout.newTab().setText("UPCOMING"));
        tabLayout.addTab(tabLayout.newTab().setText("REQUESTS"));

        FragmentManager fragmentManager = getSupportFragmentManager();
        pagerAdapter = new HomePagerAdapter(fragmentManager, getLifecycle());
        viewPager2.setAdapter(pagerAdapter);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager2.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                //do nothing
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                //do nothing
            }
        });

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                tabLayout.selectTab(tabLayout.getTabAt(position));
            }
        });
    }
}