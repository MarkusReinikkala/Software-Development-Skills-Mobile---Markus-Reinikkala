package com.example.project;

public class Melee extends Item {
    public Melee() {
        super("Improve your sword!", "Increases melee damage by 50%.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setMeleeDamage(activity.getMeleeDamage() * 1.5F);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}