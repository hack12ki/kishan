package com.example.MoneyManager.Database.POJO;

import androidx.room.ColumnInfo;

public class AccountBalance {
    @ColumnInfo(name = "accountId")
    public int accountId;

    @ColumnInfo(name = "balance")
    public double balance;
}
