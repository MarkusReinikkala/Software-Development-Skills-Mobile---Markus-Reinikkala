package com.example.project;

public class ManaFlask extends Item {
    public ManaFlask() {
        super("Mana Flask", "Action: Restore 50% of mana.", R.drawable.pink);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        activity.setMana(Math.min(activity.getMaxMana(), activity.getMana() + 2));
        return true;
    }
}