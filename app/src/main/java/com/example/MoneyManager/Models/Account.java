package com.example.MoneyManager.Models;

public class Account {
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_CARD = 1;

    private String name;
    private double balance;
    private boolean isLiability;
    private int type;

    // For Card type
    private double balancePayable;
    private double outstandingBalance;

    public Account(String name, double balance, boolean isLiability) {
        this.name = name;
        this.balance = balance;
        this.isLiability = isLiability;
        this.type = TYPE_NORMAL;
    }

    // Card account
    public Account(String name, double balancePayable, double outstandingBalance) {
        this.name = name;
        this.balancePayable = balancePayable;
        this.outstandingBalance = outstandingBalance;
        this.type = TYPE_CARD;
    }

    public int getType() { return type; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
    public boolean isLiability() { return isLiability; }
    public double getBalancePayable() { return balancePayable; }
    public double getOutstandingBalance() { return outstandingBalance; }
}

