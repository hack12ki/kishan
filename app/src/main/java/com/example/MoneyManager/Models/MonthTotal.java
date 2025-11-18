package com.example.MoneyManager.Models;

public class MonthTotal {
    public long total;
    public int monthNumber; // 1 = Jan, 2 = Feb...

    public MonthTotal(long total, int monthNumber) {
        this.total = total;
        this.monthNumber = monthNumber;
    }
}

