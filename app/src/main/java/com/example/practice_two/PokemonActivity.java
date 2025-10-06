package com.example.practice_two;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.List;

public class PokemonActivity extends AppCompatActivity {

    private static final int MAX_STAT_VALUE = 150;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pokemon);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Pokemon pokemon = (Pokemon) getIntent().getSerializableExtra(MainActivity.EXTRA_POKEMON);

        if (pokemon != null) {
            TextView nameTextView = findViewById(R.id.pokemon_name);
            TextView heightTextView = findViewById(R.id.pokemon_height);
            TextView weightTextView = findViewById(R.id.pokemon_weight);
            ImageView spriteImageView = findViewById(R.id.pokemon_sprite);
            TextView typeTextView = findViewById(R.id.pokemon_type);
            TextView hpLabelTextView = findViewById(R.id.pokemon_hp);
            ProgressBar hpProgressBar = findViewById(R.id.pokemon_hp_bar);

            String typeName = getTypeString(pokemon.getTypes());
            typeTextView.setText(String.format("Tipo: %s", typeName));

            int hpStat = getStatValue(pokemon.getStats(), "hp");

            if (hpProgressBar != null) {
                hpProgressBar.setMax(MAX_STAT_VALUE);
                hpProgressBar.setProgress(hpStat);
            }
            if (hpLabelTextView != null) {
                hpLabelTextView.setText("HP: " + hpStat);
            }

            String spriteUrl = getSpriteUrl(pokemon);

            if (spriteUrl != null && spriteImageView != null) {
                Glide.with(this)
                        .load(spriteUrl)
                        .placeholder(R.drawable.pokeball)
                        .error(R.drawable.pokeball)
                        .into(spriteImageView);
            }

            nameTextView.setText("Nome: " + pokemon.getName().toUpperCase());
            heightTextView.setText("Altura: " + pokemon.getHeight() + " decímetro");
            weightTextView.setText("Peso: " + pokemon.getWeight() + " hectograma");

        } else {
            Toast.makeText(this, "Erro: Detalhes do Pokémon não encontrados.", Toast.LENGTH_LONG).show();
            finish();
        }

        Button buttonBack = findViewById(R.id.buttonBack);

        if (buttonBack != null) {
            buttonBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }
    }

    private String getSpriteUrl(Pokemon pokemon) {
        Pokemon.Sprites sprites = pokemon.getSprites();
        if (sprites != null && sprites.getOther() != null && sprites.getOther().getHome() != null) {
            return sprites.getOther().getHome().getFrontDefault();
        }
        return null;
    }

    private String getTypeString(List<Pokemon.TypeWrapper> types) {
        if (types == null || types.isEmpty()) {
            return "N/A";
        }

        StringBuilder typeNames = new StringBuilder();
        for (int i = 0; i < types.size(); i++) {
            Pokemon.TypeWrapper wrapper = types.get(i);

            if (wrapper != null && wrapper.getType() != null) {
                String typeName = wrapper.getType().getName();

                if (typeName != null && !typeName.isEmpty()) {
                    typeNames.append(typeName.substring(0, 1).toUpperCase());
                    typeNames.append(typeName.substring(1).toLowerCase());
                }

                if (i < types.size() - 1) {
                    typeNames.append(" / ");
                }
            }
        }
        return typeNames.toString();
    }

    private int getStatValue(List<Pokemon.StatWrapper> stats, String statName) {
        if (stats == null) return 0;

        for (Pokemon.StatWrapper wrapper : stats) {
            if (wrapper.getStat() != null && wrapper.getStat().getName().equals(statName)) {
                return wrapper.getBaseStat();
            }
        }
        return 0;
    }
}