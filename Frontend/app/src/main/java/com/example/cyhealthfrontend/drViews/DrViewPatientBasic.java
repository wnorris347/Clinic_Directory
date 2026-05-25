package com.example.cyhealthfrontend.drViews;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.cyhealthfrontend.R;
import androidx.viewpager2.widget.ViewPager2;

import com.example.cyhealthfrontend.patientSearch.PatientSearchActivity;
import com.google.android.material.tabs.TabLayout;

/**
 * @author normanb
 */
/**
 * The overall page for the doctor to view patient data.
 * This includes the tab view
 */
public class DrViewPatientBasic extends AppCompatActivity implements View.OnClickListener{
    /**
     * The 3 tabs for this activity
     */
    TabLayout tabLayout;
    /**
     * ViewPager2 for the Fragments.
     */
    ViewPager2 viewPager2;
    /**
     * TextView displaying whose file is being displayed.
     */
    TextView t_pageLabel;
    /**
     * The logic class to determine which tab's information to display
     */
    MyViewPagerAdapter myViewPagerAdapter;
    /**
     * User ID.
     */
    private int id, userInfoID;
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dr_view_patient_basic);

        Intent intent = getIntent();
        String s_patientName = intent.getStringExtra("patientName");
        id = intent.getIntExtra("id", 1);
        userInfoID = intent.getIntExtra("userInfoID", 1);
        userType = intent.getStringExtra("userType");

        tabLayout = findViewById(R.id.tab_layout);
        viewPager2 =findViewById(R.id.view_pager);
        t_pageLabel = findViewById(R.id.fullName);
        myViewPagerAdapter = new MyViewPagerAdapter(this);
        viewPager2.setAdapter(myViewPagerAdapter);
        
        t_pageLabel.setText(s_patientName + "'s File");

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager2.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                tabLayout.getTabAt(position).select();
            }
        });

        findViewById(R.id.go_back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // return to patient search activity:
        if (v.getId() == R.id.go_back)  {
            Intent intent = new Intent(this, PatientSearchActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userType", userType);
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        }
    }
}
