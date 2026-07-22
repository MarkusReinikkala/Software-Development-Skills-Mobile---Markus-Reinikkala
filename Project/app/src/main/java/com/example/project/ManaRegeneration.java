package com.example.project;

public class ManaRegeneration extends Item {
    public ManaRegeneration() {
        super("Improve your mana regeneration!", "Regenerate 25% of your mana each turn", R.drawable.pink);
    }
    @Override
    public void onPickUp(BattleActivity activity) {
        activity.setManaRegen(activity.getManaRegen() + 1);
    }
    @Override
    public boolean onActivate(BattleActivity activity) {
        return false;
    }
}