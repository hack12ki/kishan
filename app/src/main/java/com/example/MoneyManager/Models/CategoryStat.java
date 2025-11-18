package com.example.MoneyManager.Models;

import androidx.room.Ignore;

public class CategoryStat {
    public String category;   // should match the column type
    public Double total;
    public  Double amount;

    @Ignore
    public int percent;
    @Ignore
    public int color;

    public CategoryStat(String category, Double total) {
        this.category = category;
        this.total = total;

    }
    public CategoryStat(String category, double amount, int percent, int color) {
        this.percent = percent;
        this.color = color;
        this.amount = amount;
        this.category = category;

    }
}
