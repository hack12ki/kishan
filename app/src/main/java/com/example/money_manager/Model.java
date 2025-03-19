package com.example.money_manager;

import android.content.Context;

import androidx.lifecycle.ViewModel;

import com.example.money_manager.Database.MyDatabase;
import com.example.money_manager.Database.entity.Transaction;

import java.util.List;

public class Model extends ViewModel {

    MyDatabase myDatabase;
    Context context;
    Utils utils;
    int transMonth;
    int transYear;



    public Model(Context context){
        this.context = context;
        myDatabase = MyDatabase.getDb(context);
        utils = new Utils();
    }
    public  List<Transaction> getAllTransaction(){
        return myDatabase.transactionDao().getAllTransaction();
    }

    public  List<Transaction> getTransaction(long start,long end) {
        return myDatabase.transactionDao().getTransaction(start,end);
    }

    public void addTransaction(Transaction transaction){
        myDatabase.transactionDao().addTransaction(transaction);
    }

    public double getDailyIncome(int year,int month,int day){
        return myDatabase.transactionDao().getIncome(utils.getStartDayTime(year, month, day), utils.getEndDayTime(year, month, day));
    }

    public double getDailyExpense(int year,int month,int day){
        return myDatabase.transactionDao().getExpense(utils.getStartDayTime(year, month, day), utils.getEndDayTime(year, month, day));
    }

    public double getMonthlyIncome(int year,int month){
        return myDatabase.transactionDao().getIncome(utils.getStartMonthTime(year, month), utils.getEndMonthTime(year, month));
    }

    public double getMonthlyExpense(int year,int month){
        return myDatabase.transactionDao().getExpense(utils.getStartMonthTime(year, month), utils.getEndMonthTime(year, month));
    }

    public void setTransMonth(int transMonth) {
        this.transMonth = transMonth;
    }
    public void setTransYear(int transYear) {
        this.transYear = transYear;
    }
    public int getTransMonth() {
        return transMonth;
    }
    public int getTransYear() {
        return transYear;
    }
}
