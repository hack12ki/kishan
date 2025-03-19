package com.example.money_manager.Database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transaction")
public class Transaction {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo
    private int type;

    @ColumnInfo
    private long dateTime;

    @ColumnInfo
    private int TypeReptInst;

    @ColumnInfo
    private int repeatInstallment;

    @ColumnInfo(defaultValue = "0")
    private double amount;

    @ColumnInfo(defaultValue = "0")
    private double fee;

    @ColumnInfo
    private String from;

    @ColumnInfo
    private String to;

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

    public Transaction(int type, long dateTime, int typeReptInst, int repeatInstallment, double amount, double fee,
                       String from, String to, String category, String subCategory, String account, String note, String description,
                       String image1, String image2, String image3) {
        this.type = type;
        this.dateTime = dateTime;
        TypeReptInst = typeReptInst;
        this.repeatInstallment = repeatInstallment;
        this.amount = amount;
        this.fee = fee;
        this.from = from;
        this.to = to;
        this.category = category;
        this.subCategory = subCategory;
        this.account = account;
        this.note = note;
        this.description = description;
        this.image1 = image1;
        this.image2 = image2;
        this.image3 = image3;
    }

    public Transaction() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public long getDateTime() {
        return dateTime;
    }

    public void setDateTime(long dateTime) {
        this.dateTime = dateTime;
    }

    public int getTypeReptInst() {
        return TypeReptInst;
    }

    public void setTypeReptInst(int typeReptInst) {
        TypeReptInst = typeReptInst;
    }

    public int getRepeatInstallment() {
        return repeatInstallment;
    }

    public void setRepeatInstallment(int repeatInstallment) {
        this.repeatInstallment = repeatInstallment;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getImage3() {
        return image3;
    }

    public void setImage3(String image3) {
        this.image3 = image3;
    }
}
