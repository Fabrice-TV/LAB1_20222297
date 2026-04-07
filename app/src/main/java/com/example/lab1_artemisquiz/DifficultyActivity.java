package com.example.lab1_artemisquiz;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class DifficultyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_difficulty);

        // Activar botón de regreso en la App Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("ArtemisQuiz");
        }

        // Mostrar nombre del jugador
        GameData gameData = GameData.getInstance();
        TextView tvNombre = findViewById(R.id.tvNombreJugador);
        tvNombre.setText(gameData.getNombre());

        // Configurar clicks
        Button btnFacil = findViewById(R.id.btnFacil);
        Button btnDificil = findViewById(R.id.btnDificil);
        Button btnAleatorio = findViewById(R.id.btnAleatorio);

        btnFacil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { abrirQuiz("Fácil"); }
        });
        btnDificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { abrirQuiz("Difícil"); }
        });
        btnAleatorio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { abrirQuiz("Aleatorio"); }
        });
    }

    // Menú superior con botón de perfil
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_quiz, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            // Botón ← regresa a la página de inicio
            finish();
            return true;
        } else if (id == R.id.action_profile) {
            // Abrir perfil
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void abrirQuiz(String dificultad) {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra("dificultad", dificultad);
        startActivity(intent);
    }
}