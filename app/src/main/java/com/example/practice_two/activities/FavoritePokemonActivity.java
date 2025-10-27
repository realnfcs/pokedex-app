package com.example.practice_two.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice_two.R;
import com.example.practice_two.models.Pokemon;
import com.example.practice_two.utils.FavoritesPokemons;
import com.example.practice_two.utils.PokemonSpriteAdapter;

import java.util.ArrayList;

public class FavoritePokemonActivity extends AppCompatActivity implements PokemonSpriteAdapter.OnItemClickListener {

    private RecyclerView recyclerViewFavorites;
    private Button buttonBack;
    private PokemonSpriteAdapter adapter;
    private FavoritesPokemons favoritesPokemons;
    private ArrayList<Pokemon> pokemons;
    public static final String EXTRA_POKEMON = "pokemon_object";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favorite_pokemon);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        buttonBack = findViewById(R.id.button_back);

        favoritesPokemons = new FavoritesPokemons(this);
        recyclerViewFavorites = findViewById(R.id.recyclerViewFavorites);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerViewFavorites.setLayoutManager(layoutManager);
        recyclerViewFavorites.setHasFixedSize(true);
        recyclerViewFavorites.addItemDecoration(new DividerItemDecoration(getApplicationContext(), LinearLayout.VERTICAL));

        pokemons = new ArrayList<>();
        pokemons.addAll(favoritesPokemons.getFavoritePokemons());
        System.out.println(pokemons.size());
        adapter = new PokemonSpriteAdapter(pokemons, this);
        recyclerViewFavorites.setAdapter(adapter);

        buttonBack.setOnClickListener(v -> {
            Intent intent = new Intent(FavoritePokemonActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }

    // Implementação da interface OnItemClickListener do Adapter
    @Override
    public void onItemClick(Pokemon pokemon) {
        Intent intent = new Intent(this, PokemonActivity.class);
        intent.putExtra(EXTRA_POKEMON, pokemon);
        startActivity(intent);
    }
}