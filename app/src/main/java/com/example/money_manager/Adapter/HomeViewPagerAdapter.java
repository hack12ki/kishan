package com.example.money_manager.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.money_manager.Fragment.AccountsFragment;
import com.example.money_manager.Fragment.MoreFragment;
import com.example.money_manager.Fragment.StatisticsFragment;
import com.example.money_manager.Fragment.TransactionFragment;

public class HomeViewPagerAdapter extends FragmentPagerAdapter {


    public HomeViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position){
            case 0:
                return new TransactionFragment();
            case 1:
                return new StatisticsFragment();
            case 2:
                return new AccountsFragment();
            case 3:
                return new MoreFragment();
        }
        return null;
    }

    @Override
    public int getCount() {
        return 4;
    }


}
