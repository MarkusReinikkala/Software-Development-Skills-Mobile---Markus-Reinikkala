package com.example.project;

public class Magic extends Item {
    public Magic() {
        super("Improve your sorcery!", "Increases your magic damage by 50%.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setMagicDamage(activity.getMagicDamage() * 1.5F);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}