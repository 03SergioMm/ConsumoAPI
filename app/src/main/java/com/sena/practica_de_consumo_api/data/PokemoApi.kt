package com.sena.practica_de_consumo_api.data

import com.sena.practica_de_consumo_api.data.remote.PokemonResponse
import retrofit2.http.GET

interface PokemoApi {
    @GET("pokemon")
    suspend fun getPokemon(): PokemonResponse
}


