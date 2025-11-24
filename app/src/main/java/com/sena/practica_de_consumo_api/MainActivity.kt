package com.sena.practica_de_consumo_api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Surface


import com.sena.practica_de_consumo_api.ui.theme.Practica_de_consumo_APITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           Practica_de_consumo_APITheme {
               Surface (
                   color= MaterialTheme.colorScheme.background,
               ){
                    App()
               }
           }
        }
    }
}

