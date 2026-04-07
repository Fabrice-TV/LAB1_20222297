package com.example.lab1_artemisquiz;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // App Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("ArtemisQuiz");
        }

        // Recibir extras
        String dificultad = getIntent().getStringExtra("dificultad");
        int puntajeTotal = getIntent().getIntExtra("puntajeTotal", 0);

        // Vincular vistas
        TextView tvDificultad = findViewById(R.id.tvDificultadResult);
        TextView tvPuntaje = findViewById(R.id.tvPuntajeTotal);
        Button btnVolverAJugar = findViewById(R.id.btnVolverAJugar);

        tvDificultad.setText(dificultad);
        tvPuntaje.setText(String.valueOf(puntajeTotal));

        if (puntajeTotal >= 0) {
            tvPuntaje.setTextColor(Color.parseColor("#4CAF50"));
        } else {
            tvPuntaje.setTextColor(Color.parseColor("#F44336"));
        }

        // Volver a jugar - va a selección de dificultad con datos reseteados
        btnVolverAJugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultActivity.this, DifficultyActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_quiz, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.action_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}