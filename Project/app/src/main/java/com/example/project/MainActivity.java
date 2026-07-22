package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RotatingImage rotatingImage = findViewById(R.id.bg);
        ArrayList<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.dungeon);
        imageList.add(R.drawable.dungeon);
        rotatingImage.start(imageList);

        Button play = findViewById(R.id.play);
        play.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BattleActivity.class);
            startActivity(intent);
        });


        //rotatingImage = findViewById(R.id.title);
        //ArrayList<Integer> imageList2 = new ArrayList<>();
        //imageList2.add(R.drawable.green);
        //imageList2.add(R.drawable.green2);
        //rotatingImage.start(imageList2);

        }
}