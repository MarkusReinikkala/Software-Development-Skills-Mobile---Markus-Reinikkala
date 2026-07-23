package com.example.project;

public class Wand extends Item {

    public Wand() {super("Magic Wand", "Action: Spend full mana to ignite the enemy, they take stacking magic damage each turn!", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        if (activity.getMana() >= activity.getMaxMana()) {
            activity.setEnemyBurn(activity.getEnemyBurn() + activity.getMagicDamage());
            activity.setMana(0);
            return true;
        }
        return false;
    }
}