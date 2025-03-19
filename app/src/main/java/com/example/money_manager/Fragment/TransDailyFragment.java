package com.example.money_manager.Fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.example.money_manager.Adapter.TransDailyRVAdapter;
import com.example.money_manager.Database.entity.Transaction;
import com.example.money_manager.Models.TransDailyRVList;
import com.example.money_manager.R;
import com.example.money_manager.Model;
import com.example.money_manager.Utils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class TransDailyFragment extends Fragment{

    private final int TYPE_HEADER = 0;
    private final int TYPE_DATA = 1;
    View view;
    Model model;
    RecyclerView recyclerView;
    LinearLayout llTransNoData;
    TransDailyRVAdapter adapter;
    List<Transaction> transactionsList;
    List<TransDailyRVList> list;
    Utils utils;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_trans_daily, container, false);
        return view;
    }

    private void init() {

        recyclerView = view.findViewById(R.id.recyclerView);
        llTransNoData = view.findViewById(R.id.llTransNoData);

        model = new Model(getContext());
        utils = new Utils();
    }



    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        init();
        loadFragment();
    }

    private void loadFragment() {

        loadTransaction();

    }

    private void loadTransaction(){
        Calendar calendar = Calendar.getInstance();

        SharedPreferences pref = getContext().getSharedPreferences("Transaction_Month", Context.MODE_PRIVATE);

        int year = pref.getInt("year",2025);
        int month = pref.getInt("month",1);

        Log.d("TAG", "loadTransaction: "+year+"  "+month);
        transactionsList = model.getTransaction(utils.getStartMonthTime(year,month),utils.getEndMonthTime(year,month));
        list = new ArrayList<>();

        int prevDate =-1;
        for(int i=0;i<transactionsList.size();i++){
            calendar.setTimeInMillis(transactionsList.get(i).getDateTime());
            int curDate = calendar.get(Calendar.DATE);
            if(curDate != prevDate)
            {
                list.add(new TransDailyRVList(TYPE_HEADER, calendar.getTimeInMillis(), model.getDailyIncome(year,month,curDate), model.getDailyExpense(year,month,curDate)));
                prevDate = curDate;
            }
            list.add(new TransDailyRVList(TYPE_DATA,transactionsList.get(i)));

        }

//        if(transactionsList.size() == 0){
//
//        }
//        else{

//        for(int i=0;i<transactionsList.size();i++){
//            list.add(new TransDailyRVList(TYPE_DATA,transactionsList.get(i)));
//        }
//
//        list.add(new TransDailyRVList(TYPE_HEADER,1656,155,65));
//        for(int i=0;i<transactionsList.size();i++){
//            list.add(new TransDailyRVList(TYPE_DATA,transactionsList.get(i)));
//        }
//
//        list.add(new TransDailyRVList(TYPE_HEADER,564,5661,92545));
//        for(int i=0;i<transactionsList.size();i++){
//            list.add(new TransDailyRVList(TYPE_DATA,transactionsList.get(i)));
//        }

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter =new TransDailyRVAdapter(getContext(),list);
        recyclerView.setAdapter(adapter);
//        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadTransaction();
    }

}