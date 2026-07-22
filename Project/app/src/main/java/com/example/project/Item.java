package com.example.project;

import androidx.annotation.DrawableRes;

public abstract class Item {
    private String name;
    private String description;
    private @DrawableRes int imageResId;

    public Item(String name, String description, @DrawableRes int imageResId) {
        this.name = name;
        this.description = description;
        this.imageResId = imageResId;
    }

    public abstract void onPickUp(BattleActivity activity);

    public abstract boolean onActivate(BattleActivity activity);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(@DrawableRes int imageResId) {
        this.imageResId = imageResId;
    }
}