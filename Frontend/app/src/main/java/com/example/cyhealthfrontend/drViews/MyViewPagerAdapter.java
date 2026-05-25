package com.example.cyhealthfrontend.drViews;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.cyhealthfrontend.drViews.patientdatafragments.BasicPatientInfoFragment;
import com.example.cyhealthfrontend.drViews.patientdatafragments.MedicalPatientInfoFragment;
import com.example.cyhealthfrontend.drViews.patientdatafragments.LabResultsPatientInfoFragment;

/**
 * @author normanb
 */
/**
 * The logic class that determines which of the tabs in the layout has been clicked
 */
public class MyViewPagerAdapter  extends FragmentStateAdapter {
    public MyViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 0:
                return new BasicPatientInfoFragment();
            case 1:
                return new MedicalPatientInfoFragment();
            case 2:
                return new LabResultsPatientInfoFragment();
            default:
                return new BasicPatientInfoFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
