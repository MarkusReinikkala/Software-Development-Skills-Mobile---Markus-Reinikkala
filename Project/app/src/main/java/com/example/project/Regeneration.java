package com.example.project;

public class Regeneration extends Item {
    public Regeneration() {
        super("Improve your life regeneration!", "Increases life you regenerate after each victory by 50%.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setLifeRegen(activity.getLifeRegen() * 1.5F);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}