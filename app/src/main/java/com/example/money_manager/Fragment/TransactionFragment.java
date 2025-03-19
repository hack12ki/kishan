package com.example.money_manager.Fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.money_manager.Adapter.TransViewPagerAdapter;
import com.example.money_manager.Model;
import com.example.money_manager.R;
import com.example.money_manager.Utils;
import com.example.money_manager.activity.TransEntryActivity;

import java.time.LocalDateTime;


public class TransactionFragment extends Fragment{

    View view;
    ViewPager viewPager;
    LinearLayout tabLayout;
    LinearLayout[] tabItem;
    TextView[] txtTabItem;
    View[] llTabItem;
    ImageView imgAdd;
    Model model;
    Utils utils;
    TextView txtMonthYear,txtIncome,txtExpense,txtTotal;

    int transMonth,transYear;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_transaction, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        init();

        TransViewPagerAdapter adapter = new TransViewPagerAdapter(getChildFragmentManager());
        viewPager.setAdapter(adapter);
        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                for(int i=0;i<5;i++){
                    txtTabItem[i].setTextColor(getResources().getColor(R.color.stroke));
                    llTabItem[i].setBackgroundColor(getResources().getColor(R.color.stroke));
                }
                txtTabItem[position].setTextColor(getResources().getColor(R.color.black));
                llTabItem[position].setBackgroundColor(getResources().getColor(R.color.blue));
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        tabOnClickListeners();

        imgAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(viewPager.getCurrentItem()==4){

                }
                else{
                    Intent iTransEntry = new Intent(getContext(), TransEntryActivity.class);
                    startActivityForResult(iTransEntry,100);
                }
            }
        });


        super.onViewCreated(view, savedInstanceState);
    }

    private void init() {
        tabItem = new LinearLayout[5];
        txtTabItem = new TextView[5];
        llTabItem = new View[5];

        viewPager = view.findViewById(R.id.viewPager);
        tabLayout = view.findViewById(R.id.tabLayout);

        txtMonthYear = view.findViewById(R.id.txtMonthYear);
        txtTabItem[0] = view.findViewById(R.id.txtTabItemDaily);
        llTabItem[0] = view.findViewById(R.id.llTabItemDaily);
        tabItem[0] = view.findViewById(R.id.tabItemDaily);
        txtTabItem[1] = view.findViewById(R.id.txtTabItemCalendar);
        llTabItem[1] = view.findViewById(R.id.llTabItemCalendar);
        tabItem[1] = view.findViewById(R.id.tabItemCalendar);
        txtTabItem[2] = view.findViewById(R.id.txtTabItemMonthly);
        llTabItem[2] = view.findViewById(R.id.llTabItemMonthly);
        tabItem[2] = view.findViewById(R.id.tabItemMonthly);
        txtTabItem[3] = view.findViewById(R.id.txtTabItemTotal);
        llTabItem[3] = view.findViewById(R.id.llTabItemTotal);
        tabItem[3] = view.findViewById(R.id.tabItemTotal);
        txtTabItem[4] = view.findViewById(R.id.txtTabItemNote);
        llTabItem[4] = view.findViewById(R.id.llTabItemNote);
        tabItem[4] = view.findViewById(R.id.tabItemNote);
        txtIncome = view.findViewById(R.id.txtIncome);
        txtExpense = view.findViewById(R.id.txtExpense);
        txtTotal = view.findViewById(R.id.txtTotal);

        imgAdd = view.findViewById(R.id.imgAdd);

        model = new Model(getContext());
        utils = new Utils();
    }

    private void tabOnClickListeners(){
        tabItem[0].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPager.setCurrentItem(0,false);
            }
        });
        tabItem[1].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPager.setCurrentItem(1,false);
            }
        });
        tabItem[2].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPager.setCurrentItem(2,false);
            }
        });
        tabItem[3].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPager.setCurrentItem(3,false);
            }
        });
        tabItem[4].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPager.setCurrentItem(4,false);
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            SharedPreferences pref = getContext().getSharedPreferences("Transaction_Month", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = pref.edit();
            editor.putInt("month",LocalDateTime.now().getMonthValue());
            editor.putInt("year",LocalDateTime.now().getYear());
            editor.apply();

            Log.d("TAG", "onStart: "+LocalDateTime.now().getYear()+" "+LocalDateTime.now().getMonthValue());
        }
    }

    @Override
    public void onResume() {
        super.onResume();

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
    }

}