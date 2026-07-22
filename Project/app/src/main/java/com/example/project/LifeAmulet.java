package com.example.project;

public class LifeAmulet extends Item {
    public LifeAmulet() {
        super("Life Amulet", "Action: Spend full mana to restore 50% of life.", R.drawable.pink);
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
            activity.setLife(Math.min(activity.getMaxLife(), activity.getLife() + healAmount));
            return true;
        }
        return false;
    }
}