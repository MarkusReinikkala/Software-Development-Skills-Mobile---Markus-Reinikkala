package com.example.project;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class LootAdapter extends RecyclerView.Adapter<LootAdapter.LootViewHolder> {
    private final ArrayList<Item> choices;
    private final BattleActivity activity;
    public LootAdapter(ArrayList<Item> choices, BattleActivity activity) {
        this.choices = choices;
        this.activity = activity;
    }
    @NonNull
    @Override
    public LootViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemView itemView = new ItemView(activity);
        itemView.setLayoutParams(new RecyclerView.LayoutParams(
                RecyclerView.LayoutParams.MATCH_PARENT,
                RecyclerView.LayoutParams.WRAP_CONTENT
        ));
        return new LootViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull LootViewHolder holder, int position) {
        Item item = choices.get(position);
        ItemView itemView = (ItemView) holder.itemView;
        itemView.setItem(item);
        itemView.setName(item);

        itemView.setOnClickListener(v -> activity.onLootSelected(item));
    }

    @Override
    public int getItemCount() {
        return choices.size();
    }

    static class LootViewHolder extends RecyclerView.ViewHolder {
        LootViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}