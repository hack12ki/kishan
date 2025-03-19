package com.example.money_manager.Database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity (tableName = "transfer")
public class Transfer {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo
    private long dateTime;

    @ColumnInfo
    private int repeat;

    @ColumnInfo
    private double amount;

    @ColumnInfo(defaultValue = "0")
    private double fee;

    @ColumnInfo
    private String from;

    @ColumnInfo
    private String to;

    @ColumnInfo
    private String note;

    @ColumnInfo
    private String description;

    @ColumnInfo
    private String image1;

    @ColumnInfo
    private String image2;

    @ColumnInfo
    private String image3;

    public Transfer(long dateTime, int repeat, double amount, double fee, String from, String to, String note,
                    String description, String image1, String image2, String image3) {
        this.dateTime = dateTime;
        this.repeat = repeat;
        this.amount = amount;
        this.fee = fee;
        this.from = from;
        this.to = to;
        this.note = note;
        this.description = description;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Transfer(long dateTime, int repeat, double amount, double fee, String from, String to) {
        this.dateTime = dateTime;
        this.repeat = repeat;
        this.amount = amount;
        this.fee = fee;
        this.from = from;
        this.to = to;
    }
    public Transfer(){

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

    public double getFee() {
        return fee;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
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

    public void setFee(double fee) {
        this.fee = fee;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setTo(String to) {
        this.to = to;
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
