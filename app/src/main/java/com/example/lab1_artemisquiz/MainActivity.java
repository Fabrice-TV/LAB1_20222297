package com.example.lab1_artemisquiz;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etNombre = findViewById(R.id.etNombre);
    }

    public void entrar(View view) {
        String nombre = etNombre.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese su nombre",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Guardar datos en el singleton
        GameData gameData = GameData.getInstance();
        gameData.setNombre(nombre);
        gameData.setHoraInicio(System.currentTimeMillis());

        Intent intent = new Intent(this, DifficultyActivity.class);
        startActivity(intent);
    }
}