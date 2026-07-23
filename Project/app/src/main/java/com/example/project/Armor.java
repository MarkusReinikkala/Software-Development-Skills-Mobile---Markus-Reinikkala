package com.example.project;

public class Armor extends Item {

    public Armor() {
        super("Improve your armor!", "Increases your maximum life by 50%.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setMaxLife(activity.getMaxLife() * 1.5F);
        activity.setLife(activity.getLife() * 1.5F);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}