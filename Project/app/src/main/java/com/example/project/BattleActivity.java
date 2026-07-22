package com.example.project;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.GridLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Random;

public class BattleActivity extends AppCompatActivity {
    private RotatingImage enemyImage;
    private RotatingImage hitEffect;
    private RotatingImage fire;
    private TextView enemyLifeLabel;
    private TextView chooseActionLabel;
    private final Random random = new Random();
    private ProgressBar playerHealthBar;
    private ProgressBar playerManaBar;
    private ProgressBar enemyHealthBar;
    private final ArrayList<Item> inventory = new ArrayList<>();
    private GridLayout itemsContainer;
    private RecyclerView lootList;
    private final Handler battleHandler = new Handler(Looper.getMainLooper());

    private boolean isAnimating = false;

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
    private int level = 0;
    private float maxLife = 8F;
    private float life = 8F;
    private final int maxMana = 4;
    private int mana = 4;
    private float meleeDamage = 2F;
    private float magicDamage = 1F;
    private float enemyLife;
    private float maxEnemyLife;
    private float enemyDamage;
    private float enemyBurn = 0F;
    private int block = 0;
    private int manaRegen = 0;
    private float lifeRegen = 2F;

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
        itemsContainer = findViewById(R.id.playerInventoryList);
        playerHealthBar = findViewById(R.id.playerHealthBar);
        playerManaBar = findViewById(R.id.playerManaBar);
        enemyHealthBar = findViewById(R.id.enemyHealthBar);
        enemyImage = findViewById(R.id.enemy);
        enemyLifeLabel = findViewById(R.id.enemyLifeLabel);
        chooseActionLabel = findViewById(R.id.chooseActionLabel);
        lootList = findViewById(R.id.lootList);

        lootList.setLayoutManager(new LinearLayoutManager(this));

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


        fire = findViewById(R.id.fire);
        ArrayList<Integer> fireList = new ArrayList<>();
        fireList.add(R.drawable.fire);
        fireList.add(R.drawable.fire2);
        fire.start(fireList);

        new Sword().onPickUp(this);

        generateEnemy();
        updatePlayerHealth();
        updatePlayerMana();
    }

    void generateEnemy() {
        fire.setVisibility(View.INVISIBLE);
        enemyBurn = 0F;
        float scale = (float) Math.pow(1.25F, level);
        enemyLife = (random.nextFloat() * 2F + 2F) * scale;
        maxEnemyLife = enemyLife;
        enemyDamage = (random.nextFloat() * 0.5F + 0.5F) * scale;
        int index = random.nextInt(enemies.length);
        int[] imgs = enemies[index];
        enemyLifeLabel.setText(enemyNames[index]);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(imgs[0]);
        list.add(imgs[1]);
        enemyImage.start(list);
        updateEnemyHealthUI();
    }

    private void updatePlayerHealth() {
        playerHealthBar.setProgress(Math.round((Math.max(0, life) / maxLife) * 100));
    }

    private void updateEnemyHealthUI() {
        enemyHealthBar.setProgress(Math.round((Math.max(0, enemyLife) / maxEnemyLife) * 100));
    }
    private void updatePlayerMana() {
        playerManaBar.setMax(maxMana);
        playerManaBar.setProgress(Math.max(0, mana));
    }
    public void addItem(Item item) {
        inventory.add(item);
        updateInventory();
    }

    private void updateInventory() {
        itemsContainer.removeAllViews();
        for (Item item : inventory) {
            ItemView itemView = new ItemView(this);
            itemView.setItem(item);
            itemView.setOnClickListener(v -> {
                if (lootList.getVisibility() == View.VISIBLE || isAnimating) {
                    return;
                }

                isAnimating = true;
                boolean success = item.onActivate(BattleActivity.this);
                if (success) {
                    battleHandler.postDelayed(this::Turn, 1024);
                } else {
                    isAnimating = false;
                }
            });
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            itemsContainer.addView(itemView, params);
        }
    }

    public void Turn() {
        if (enemyLife <= 0) {
            isAnimating = false;
            showLootSelection();
            return;
        }
        if (block == 0) {
            playEnemyAttackAnimation(false);
            this.life -= this.enemyDamage;
            updatePlayerHealth();
            if (this.life <= 0) {
                finish();
                return;
            }
        }
        else {
            playEnemyAttackAnimation(true);
            block -= 1;
        }
        battleHandler.postDelayed(() -> {
            this.enemyLife = Math.min(maxEnemyLife, this.enemyLife - this.enemyBurn);
            updateEnemyHealthUI();

            isAnimating = false;

            if (enemyLife <= 0) {
                showLootSelection();
            }
        }, 512);
    }

    public void playHitEffect() {
        battleHandler.postDelayed(() -> {
            MediaPlayer mediaPlayer = MediaPlayer.create(BattleActivity.this, R.raw.punch);
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(MediaPlayer::release);
            TranslateAnimation shake = new TranslateAnimation(0, 64, 0, 0);
            shake.setDuration(32);
            shake.setRepeatCount(8);
            shake.setRepeatMode(Animation.REVERSE);
            enemyImage.startAnimation(shake);
            hitEffect.setVisibility(View.VISIBLE);
            hitEffect.startAnimation(shake);

            if (enemyBurn > 0) {
                fire.startAnimation(shake);
            }

            hitEffect.animate().withEndAction(() -> hitEffect.setVisibility(View.INVISIBLE)).start();
        }, 256);
    }

    private void playEnemyAttackAnimation(boolean blocked) {
        TranslateAnimation lunge = new TranslateAnimation(0, 0, 0, 128);
        lunge.setDuration(256);
        lunge.setRepeatMode(Animation.REVERSE);
        lunge.setRepeatCount(1);
        enemyImage.startAnimation(lunge);

        if (enemyBurn > 0) {
            fire.startAnimation(lunge);
        }


        battleHandler.postDelayed(() -> {
            MediaPlayer mediaPlayer;
            if (blocked) {
                mediaPlayer = MediaPlayer.create(this, R.raw.block);
            }
            else {
                mediaPlayer = MediaPlayer.create(this, R.raw.punch);
            }
            mediaPlayer.start();
            mediaPlayer.setOnCompletionListener(MediaPlayer::release);
        }, 256);
    }

    private boolean hasItem(Class<?> itemClass) {
        for (Item item : inventory) {
            if (item.getClass().equals(itemClass)) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicate(ArrayList<Item> choices, Item item) {
        for (Item choice : choices) {
            if (choice.getClass().equals(item.getClass())) {
                return true;
            }
        }
        return false;
    }

    private void showLootSelection() {
        setGameElementsVisibility(View.GONE);
        ArrayList<Item> choices = new ArrayList<>();
        boolean maxActionItemsReached = inventory.size() >= 4;
        while (choices.size() < 3) {
            Item choice = getRandomItem();
            if (isDuplicate(choices, choice)) {
                continue;
            }
            boolean isActive = choice instanceof LifeAmulet || choice instanceof Sword || choice instanceof Wand || choice instanceof ManaFlask || choice instanceof Aegis;
            if (isActive) {
                if (maxActionItemsReached || hasItem(choice.getClass())) {
                    continue;
                }
            }
            choices.add(choice);
        }
        lootList.setAdapter(new LootAdapter(choices, this));
        lootList.setVisibility(View.VISIBLE);
    }
    public void onLootSelected(Item item) {
        item.onPickUp(this);
        lootList.setVisibility(View.GONE);
        setGameElementsVisibility(View.VISIBLE);
        level++;
        generateEnemy();
        isAnimating = false;

        this.life = Math.min(this.maxLife, this.life + this.lifeRegen);
        this.mana = Math.min(this.maxMana, this.mana + this.manaRegen);

        updatePlayerHealth();
        updatePlayerMana();
    }

    private void setGameElementsVisibility(int visibility) {
        enemyImage.setVisibility(visibility);
        enemyLifeLabel.setVisibility(visibility);
        enemyHealthBar.setVisibility(visibility);
        playerHealthBar.setVisibility(visibility);
        playerManaBar.setVisibility(visibility);
        chooseActionLabel.setVisibility(visibility);
        itemsContainer.setVisibility(visibility);
        fire.setVisibility(visibility);
    }

    public Item getRandomItem() {
        int roll = random.nextInt(9);
        switch (roll) {
            case 0:
                return new Armor();
            case 1:
                return new LifeAmulet();
            case 2:
                return new Magic();
            case 3:
                return new ManaFlask();
            case 4:
                return new Melee();
            case 5:
                return new Aegis();
            case 6:
                return new Regeneration();
            case 7:
                return new ManaRegeneration();
            default:
                return new Wand();
        }
    }

    public float getMaxLife() {
        return maxLife;
    }

    public void setMaxLife(float maxLife) {
        this.maxLife = maxLife;
        updatePlayerHealth();
    }

    public float getLife() {
        return life;
    }

    public void setLife(float life) {
        this.life = life;
        updatePlayerHealth();
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
        updatePlayerMana();
    }

    public float getMeleeDamage() {
        return meleeDamage;
    }

    public void setMeleeDamage(float meleeDamage) {
        this.meleeDamage = meleeDamage;
    }

    public float getMagicDamage() {
        return magicDamage;
    }

    public void setMagicDamage(float magicDamage) {
        this.magicDamage = magicDamage;
    }

    public float getEnemyBurn() {
        return enemyBurn;
    }

    public void setEnemyBurn(float enemyBurn) {
        this.enemyBurn = enemyBurn;
        fire.setVisibility(View.VISIBLE);
    }

    public float getLifeRegen() {
        return this.lifeRegen;
    }

    public void setLifeRegen(float lifeRegen) {
        this.lifeRegen = lifeRegen;
    }
    public int getManaRegen() {
        return this.manaRegen;
    }
    public void setManaRegen(int manaRegen) {
        this.manaRegen = manaRegen;
    }
    public float getEnemyLife() {
        return enemyLife;
    }
    public void setEnemyLife(float enemyLife) {
        this.enemyLife = enemyLife;
        updateEnemyHealthUI();
    }
    public void setBlock(int block) {
        this.block = block;
    }
}