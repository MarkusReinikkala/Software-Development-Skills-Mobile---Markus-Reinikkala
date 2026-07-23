package com.example.project;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class ItemView extends LinearLayout {
    private RotatingImage itemImage;
    private TextView itemDescription;

    public ItemView(Context context) {
        super(context);
        init(context);
    }

    public ItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ItemView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }
    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.sample_item_view, this, true);
        itemImage = findViewById(R.id.itemImage);
        itemDescription = findViewById(R.id.itemDescription);
    }
    public void setItem(Item item) {
        itemDescription.setText(item.getDescription());
        ArrayList<Integer> imageList = new ArrayList<>();
        imageList.add(item.getImageResId());
        imageList.add(item.getImageResId());
        itemImage.start(imageList);
    }

    public void addName(Item item) {
        itemDescription.setText(item.getName() + "\n"+  itemDescription.getText());
        ArrayList<Integer> imageList = new ArrayList<>();
        imageList.add(item.getImageResId());
        imageList.add(item.getImageResId());
        itemImage.start(imageList);
    }

}