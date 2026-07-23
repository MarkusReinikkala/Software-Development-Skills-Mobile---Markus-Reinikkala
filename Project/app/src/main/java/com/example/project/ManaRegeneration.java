package com.example.project;

public class ManaRegeneration extends Item {
    public ManaRegeneration() {
        super("Improve your mana regeneration!", "Regenerate 50% of your mana after each victory.", R.drawable.ic_launcher_foreground);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setManaRegen(activity.getManaRegen() + 2);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}