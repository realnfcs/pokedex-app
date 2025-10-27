package com.example.practice_two.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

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
import com.example.practice_two.services.PokeApiService;
import com.example.practice_two.utils.FavoritesPokemons;
import com.example.practice_two.utils.PokemonSpriteAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity implements PokemonSpriteAdapter.OnItemClickListener {

    private static final String TAG = "MainActivity";
    private static final String BASE_URL = "https://pokeapi.co/api/v2/";
    public static final String EXTRA_POKEMON = "pokemon_object";

    private PokeApiService apiService;
    private RecyclerView recyclerView;
    private PokemonSpriteAdapter adapter;
    private List<Pokemon> pokemonDataList = new ArrayList<>();
    private FavoritesPokemons favoritesPokemons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText inputPokemon = findViewById(R.id.inputPokemon);
        Button buttonSearch = findViewById(R.id.buttonSearch);
        Button buttonFavorites = findViewById(R.id.button_favorites);

        recyclerView = findViewById(R.id.recyclerViewFavorites);
        recyclerView.addItemDecoration(new DividerItemDecoration(getApplicationContext(), LinearLayout.VERTICAL));
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        adapter = new PokemonSpriteAdapter(pokemonDataList, this);
        recyclerView.setAdapter(adapter);

        favoritesPokemons = new FavoritesPokemons(MainActivity.this);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(PokeApiService.class);

        buttonSearch.setOnClickListener(v -> {
            String name = inputPokemon.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(MainActivity.this, "Por favor, digite o nome ou ID do Pokémon.", Toast.LENGTH_SHORT).show();
            } else {
                searchPokemon(name.toLowerCase());
            }
        });

        buttonFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FavoritePokemonActivity.class);
                startActivity(intent);
            }
        });
    }

    private void searchPokemon(String name) {
        Toast.makeText(this, "Buscando Pokémon: " + name, Toast.LENGTH_SHORT).show();

        Call<Pokemon> call = apiService.getPokemonDetails(name);
        call.enqueue(new Callback<Pokemon>() {
            @Override
            public void onResponse(Call<Pokemon> call, Response<Pokemon> response) {
                pokemonDataList.clear();

                if (response.isSuccessful() && response.body() != null) {
                    Pokemon foundPokemon = response.body();
                    pokemonDataList.add(foundPokemon);
                } else {
                    Toast.makeText(MainActivity.this, "Pokémon '" + name + "' não encontrado.", Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Erro ao buscar detalhes de " + name + ": " + response.code());
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<Pokemon> call, Throwable t) {
                Log.e(TAG, "Falha na conexão: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Erro de rede. Verifique sua conexão.", Toast.LENGTH_LONG).show();
                pokemonDataList.clear();
                adapter.notifyDataSetChanged();
            }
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