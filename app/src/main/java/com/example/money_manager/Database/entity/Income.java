package com.example.money_manager.Database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "income")
public class Income {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo
    private long dateTime;

    @ColumnInfo
    private int repeat;

    @ColumnInfo(defaultValue = "0")
    private double amount;

    @ColumnInfo
    private String category;

    @ColumnInfo
    private String subCategory;

    @ColumnInfo
    private String account;

    @ColumnInfo()
    private String note;

    @ColumnInfo
    private String description;

    @ColumnInfo
    private String image1;

    @ColumnInfo
    private String image2;

    @ColumnInfo
    private String image3;


    public Income(long dateTime, int repeat, double amount, String category, String subCategory, String account,
                  String note, String description, String image1, String image2, String image3) {
        this.dateTime = dateTime;
        this.repeat = repeat;
        this.amount = amount;
        this.category = category;
        this.subCategory = subCategory;
        this.account = account;
        this.note = note;
        this.description = description;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Income(long dateTime, int repeat, double amount, String category, String subCategory, String account, String note, String description) {
        this.dateTime = dateTime;
        this.repeat = repeat;
        this.amount = amount;
        this.category = category;
        this.subCategory = subCategory;
        this.account = account;
        this.note = note;
        this.description = description;
    }

    public Income(long dateTime, int repeat, double amount, String category, String subCategory, String account) {
        this.dateTime = dateTime;
        this.repeat = repeat;
        this.amount = amount;
        this.category = category;
        this.subCategory = subCategory;
        this.account = account;
    }

    public Income() {

    }

    public int getId() {
        return id;
    }

    public long getDateTime() {
        return dateTime;
    }

    public int getRepeat() {
        return repeat;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public String getAccount() {
        return account;
    }

    public String getNote() {
        return note;
    }

    public String getDescription() {
        return description;
    }

    public String getImage1() {
        return image1;
    }

    public String getImage2() {
        return image2;
    }

    public String getImage3() {
        return image3;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDateTime(long dateTime) {
        this.dateTime = dateTime;
    }

    public void setRepeat(int repeat) {
        this.repeat = repeat;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public void setImage3(String image3) {
        this.image3 = image3;
    }
}

