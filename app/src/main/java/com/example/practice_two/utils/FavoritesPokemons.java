package com.example.practice_two.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.practice_two.models.Pokemon;
import com.google.gson.Gson;

import java.util.ArrayList;

public class FavoritesPokemons {
    private static final String PREFS_NAME = "favorites_pokemons";
    private final SharedPreferences sharedPreferences;
    private final Gson gson = new Gson();

    public FavoritesPokemons(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveFavoritePokemon(Pokemon pokemon) {
        String pokemonJson = gson.toJson(pokemon);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        if (isPokemonFavorite(pokemon.getName())) {
            return;
        }

        editor.putString(pokemon.getName(), pokemonJson);
        editor.apply();
    }

    public boolean isPokemonFavorite(String pokemonName) {
        return sharedPreferences.contains(pokemonName);
    }

    public void removeFavoritePokemon(String pokemonName) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(pokemonName);
        editor.apply();
    }

    public ArrayList<Pokemon> getFavoritePokemons() {
        ArrayList<Pokemon> favoritePokemons = new ArrayList<>();

        for (String pokemonName : sharedPreferences.getAll().keySet()) {
            String pokemonJson = sharedPreferences.getString(pokemonName, null);
            if (pokemonJson == null) {
                continue;
            }

            Pokemon pokemon = gson.fromJson(pokemonJson, Pokemon.class);
            favoritePokemons.add(pokemon);
        }

        return favoritePokemons;
    }
}
