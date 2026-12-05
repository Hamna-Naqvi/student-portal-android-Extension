package com.example.studentportal;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class DashboardPagerAdapter
        extends FragmentStateAdapter {

    public DashboardPagerAdapter(
            @NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        if (position == 0) {
            return new HomeFragment();
        } else if (position == 1) {
            return new StudentsFragment();
        } else {
            return new ProfileFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
