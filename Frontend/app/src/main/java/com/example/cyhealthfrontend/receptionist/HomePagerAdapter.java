package com.example.cyhealthfrontend.receptionist;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * PagerAdapter for use in the Receptionist Home Page View. Will Display
 * either a ListView of Upcoming Appointment Notifications or
 * of Pending Appointment Notifications depending on the tab
 * selected in the Home Page.
 *
 */
public class HomePagerAdapter extends FragmentStateAdapter {
    /**
     * Constructor for a HomePagerAdapter.
     * @param fragmentManager
     * @param lifecycle
     */
    public HomePagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 1)
            return new NotificationsFragment();
        return new UpcomingAppointmentsFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
