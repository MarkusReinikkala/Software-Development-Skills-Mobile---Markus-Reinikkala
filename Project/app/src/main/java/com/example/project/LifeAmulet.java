package com.example.project;

public class LifeAmulet extends Item {
    public LifeAmulet() {
        super("Life Amulet", "Action: Spend full mana to restore 100% of life.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        if (activity.getMana() >= activity.getMaxMana()) {
            activity.setMana(0);
            float healAmount = activity.getMaxLife() * 0.5F;
            activity.setLife(activity.getMaxLife());
            return true;
        }
        return false;
    }
}