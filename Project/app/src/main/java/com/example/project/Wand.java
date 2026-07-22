package com.example.project;

public class Wand extends Item {

    public Wand() {super("Magic Wand", "Action: Spend full Mana to ignite the enemy, they take stacking magic damage each turn!", R.drawable.pink);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        if (activity.getMana() >= activity.getMaxMana()) {
            activity.setEnemyLifeRegen(activity.getEnemyLifeRegen() - activity.getMagicDamage());
            activity.setMana(0);
            return true;
        }
        return false;
    }
}