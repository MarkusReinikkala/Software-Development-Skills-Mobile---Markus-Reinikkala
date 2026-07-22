package com.example.project;

public class Aegis extends Item {
    public Aegis() {
        super("Aegis", "Action: Spend full mana to block the next attack.", R.drawable.pink);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        activity.setBlock(true);
        activity.setMana(0);
        return true;
    }
}