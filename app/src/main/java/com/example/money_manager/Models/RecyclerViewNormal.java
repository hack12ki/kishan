package com.example.money_manager.Models;

import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewNormal {
    String category,txt1,txt2;
    public RecyclerViewNormal(String category,String txt1,String txt2){
        this.category = category;
        this.txt1 = txt1;
        this.txt2 = txt2;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTxt1() {
        return txt1;
    }

    public void setTxt1(String txt1) {
        this.txt1 = txt1;
    }

    public String getTxt2() {
        return txt2;
    }

    public void setTxt2(String txt2) {
        this.txt2 = txt2;
    }
}
