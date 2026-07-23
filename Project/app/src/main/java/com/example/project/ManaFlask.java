package com.example.project;

public class ManaFlask extends Item {
    public ManaFlask() {
        super("Mana Flask", "Action: Restore 100% of mana.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.addItem(this);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        activity.setMana(4);
        return true;
    }
}