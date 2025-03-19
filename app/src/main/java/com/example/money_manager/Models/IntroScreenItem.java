package com.example.money_manager.Models;

public class IntroScreenItem {
    private int imageView;
    private String title, description;

    public IntroScreenItem(int imageView, String title, String description) {
        this.imageView = imageView;
        this.title = title;
        this.description = description;
    }

    public int getImageView() {
        return imageView;
    }

    public void setImageView(int imageView) {
        this.imageView = imageView;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
