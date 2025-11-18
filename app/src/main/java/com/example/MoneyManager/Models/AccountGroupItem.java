package com.example.MoneyManager.Models;

import com.example.MoneyManager.Database.POJO.AccountWithGroup;

import java.util.List;

// Parent (Group)
public class AccountGroupItem {
    private String groupName;
    private List<AccountWithGroup> accounts;
    private boolean expanded; // to toggle expand/collapse

    public AccountGroupItem(String groupName, List<AccountWithGroup> accounts) {
        this.groupName = groupName;
        this.accounts = accounts;
        this.expanded = true; // default expanded
    }

    public String getGroupName() { return groupName; }
    public List<AccountWithGroup> getAccounts() { return accounts; }
    public boolean isExpanded() { return expanded; }
    public void setExpanded(boolean expanded) { this.expanded = expanded; }
}

