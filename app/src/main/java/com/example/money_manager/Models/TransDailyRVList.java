package com.example.money_manager.Models;

import com.example.money_manager.Database.entity.Transaction;

public class TransDailyRVList {
    int type;
    Transaction transaction;
    long timeStamp;
    double income,expense;

    public TransDailyRVList(int type, Transaction transaction){
        this.type = type;
        this.transaction = transaction;
    }
    public TransDailyRVList(int type, long timeStamp, double income, double expense) {
        this.type = type;
        this.timeStamp = timeStamp;
        this.income = income;
        this.expense = expense;
    }

    public int getType() {
        return type;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public double getIncome() {
        return income;
    }

    public double getExpense() {
        return expense;
    }
}
