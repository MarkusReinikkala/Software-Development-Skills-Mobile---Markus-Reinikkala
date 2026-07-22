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

        RotatingImage bg = findViewById(R.id.bg);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(R.drawable.dungeon);
        list.add(R.drawable.dungeon);
        bg.start(list);

        Button play = findViewById(R.id.play);
        play.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BattleActivity.class);
            startActivity(intent);
        });


        //rotatingImage = findViewById(R.id.title);
        //ArrayList<Integer> list2 = new ArrayList<>();
        //list2.add(R.drawable.green);
        //list2.add(R.drawable.green2);
        //rotatingImage.start(list2);

        }
}