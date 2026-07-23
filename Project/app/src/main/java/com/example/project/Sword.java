package com.example.project;

public class Sword extends Item {

    public Sword() {
        super("Sword", "Action: Strike the enemy!", R.drawable.ic_launcher_foreground);
    }

    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }

    @Override
    public boolean onActivate(BattleActivity activity) {
        activity.setEnemyLife(activity.getEnemyLife() - activity.getMeleeDamage());
        activity.playHitEffect();
        return true;
    }
}