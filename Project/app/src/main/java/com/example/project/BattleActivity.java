package com.example.project;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class BattleActivity extends AppCompatActivity {
    private RotatingImage enemyImage;
    private RotatingImage hitEffect;
    private TextView enemyLifeLabel;
    private final Random random = new Random();
    private final int[][] enemies = {
    {R.drawable.orange, R.drawable.orange2},
    {R.drawable.green,  R.drawable.green2},
    {R.drawable.white, R.drawable.white2},
    {R.drawable.pink,  R.drawable.pink2},
    {R.drawable.black, R.drawable.black2}
    };
    private final String[] enemyNames = {
    "Skeleton",
    "Flytrap",
    "Vampire",
    "Ghoul",
    "Wraith"
    };
    private int level = 1;
    private int maxLife = 16;
    private int life = 16;
    private int maxMana = 8;
    private int mana = 8;
    private int lifeRegen = 2;
    private int manaRegen = 4;
    private int damage = 4;
    private int enemyLife;
    private int enemyDamage;
    private int enemyLifeRegen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_battle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        enemyImage = findViewById(R.id.enemy);
        enemyLifeLabel = findViewById(R.id.enemyLifeLabel);

        RotatingImage bg = findViewById(R.id.bg);
        ArrayList<Integer> bgList = new ArrayList<>();
        bgList.add(R.drawable.dungeon);
        bgList.add(R.drawable.dungeon);
        bg.start(bgList);

        hitEffect = findViewById(R.id.hitEffect);
        ArrayList<Integer> hitList = new ArrayList<>();
        hitList.add(R.drawable.smack);
        hitList.add(R.drawable.smack);
        hitEffect.start(hitList);

        generateEnemy();
    }

    void generateEnemy() {
        enemyLife = random.nextInt(16) * level;
        enemyLifeRegen = random.nextInt(2) * level;
        enemyDamage = random.nextInt(4) * level;
        int index = random.nextInt(enemies.length);
        int[] imgs = enemies[index];
        enemyLifeLabel.setText(enemyNames[index]);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(imgs[0]);
        list.add(imgs[1]);
        enemyImage.start(list);
    }
}