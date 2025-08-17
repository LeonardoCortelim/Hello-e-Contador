package com.example.hello;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int contador = 0; // variável que guarda os cliques
    private TextView textViewContador;
    private Button buttonClique;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewContador = findViewById(R.id.textViewContador);
        buttonClique = findViewById(R.id.buttonClique);


        buttonClique.setOnClickListener(v -> {
            contador++;
            textViewContador.setText("Cliques: " + contador);
        });
    }
}
