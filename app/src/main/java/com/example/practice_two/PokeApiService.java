package com.example.practice_two;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PokeApiService {

    @GET("pokemon/{idOrName}")
    Call<Pokemon> getPokemonDetails(@Path("idOrName") String idOrName);
}
