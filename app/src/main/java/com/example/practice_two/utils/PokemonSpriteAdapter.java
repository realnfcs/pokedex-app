package com.example.practice_two.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.practice_two.R;
import com.example.practice_two.models.Pokemon;

import java.util.List;

public class PokemonSpriteAdapter extends RecyclerView.Adapter<PokemonSpriteAdapter.PokemonViewHolder> {

    private List<Pokemon> pokemonList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Pokemon pokemon);
    }

    public PokemonSpriteAdapter(List<Pokemon> pokemonList, OnItemClickListener listener) {
        this.pokemonList = pokemonList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pokemon_sprite, parent, false);
        return new PokemonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        Pokemon pokemon = pokemonList.get(position);
        String pokemonName = pokemon.getName();
        String formattedName = pokemonName.substring(0, 1).toUpperCase() + pokemonName.substring(1);

        holder.pokemonName.setText(formattedName);

        Glide.with(holder.itemView.getContext())
                .load(pokemon.getSprites().getFrontDefault())
                .placeholder(R.drawable.pokeball)
                .override(300, 300)
                .fitCenter()
                .into(holder.pokemonSprite);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(pokemon);
            }
        });
    }

    @Override
    public int getItemCount() {
        return pokemonList.size();
    }

    public void updateData(List<Pokemon> newPokemonList) {
        this.pokemonList.clear();
        this.pokemonList.addAll(newPokemonList);
        notifyDataSetChanged();
    }

    public static class PokemonViewHolder extends RecyclerView.ViewHolder {
        TextView pokemonName;
        ImageView pokemonSprite;


        public PokemonViewHolder(@NonNull View itemView) {
            super(itemView);
            pokemonName = itemView.findViewById(R.id.text_view_pokemon_sprite_name);
            pokemonSprite = itemView.findViewById(R.id.image_view_pokemon_sprite);
        }
    }
}
