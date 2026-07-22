package com.example.project;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

import java.util.ArrayList;
import java.util.Random;

public class RotatingImage extends AppCompatImageView {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int currentIndex = 0;
    private ArrayList<Integer> imageIds;
    private final Random random = new Random();
    private Runnable updateRunnable;
    public RotatingImage(Context context) {
        super(context);
    }
    public RotatingImage(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
    public void start(ArrayList<Integer> images) {
        stop();
        this.imageIds = images;
        updateRunnable = new Runnable() {
            @Override
            public void run() {
                setImageDrawable(new Filter(getContext().getDrawable(imageIds.get(currentIndex))));
                currentIndex = (currentIndex + 1) % 2;
                handler.postDelayed(this, 512 + random.nextInt(512));
            }
        };
        handler.post(updateRunnable);
    }
    public void stop() {
        if (updateRunnable != null) {
            handler.removeCallbacks(updateRunnable);
        }
    }
}