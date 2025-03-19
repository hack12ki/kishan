package com.example.money_manager.Adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.money_manager.Fragment.TransCalendarFragment;
import com.example.money_manager.Fragment.TransDailyFragment;
import com.example.money_manager.Fragment.TransMonthlyFragment;
import com.example.money_manager.Fragment.TransNoteFragment;
import com.example.money_manager.Fragment.TransTotalFragment;

public class TransViewPagerAdapter extends FragmentPagerAdapter {

    TransDailyFragment transDailyFragment;
    public TransViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position){
            case 0:
                return transDailyFragment = new TransDailyFragment();
            case 1:
                return new TransCalendarFragment();
            case 2:
                return new TransMonthlyFragment();
            case 3:
                return new TransTotalFragment();
            case 4:
                return new TransNoteFragment();
        }
        return null;
    }

    @Override
    public int getCount() {
        return 5;
    }
}
