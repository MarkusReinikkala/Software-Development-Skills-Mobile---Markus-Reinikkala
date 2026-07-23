package com.example.project;

public class Aegis extends Item {
    public Aegis() {
        super("Aegis", "Action: Spend full mana to block the next TWO attacks.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        if (activity.getMana() >= activity.getMaxMana()) {
            activity.setBlock(2);
            activity.setMana(0);
            return true;
        }
        return false;
    }
}