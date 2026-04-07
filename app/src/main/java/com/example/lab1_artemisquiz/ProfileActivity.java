package com.example.lab1_artemisquiz;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // App Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("ArtemisQuiz");
        }

        GameData gameData = GameData.getInstance();

        // Vincular vistas
        TextView tvJugador = findViewById(R.id.tvJugador);
        TextView tvInicioSesion = findViewById(R.id.tvInicioSesion);
        TextView tvCantidadPartidas = findViewById(R.id.tvCantidadPartidas);
        TextView tvRachaMasLarga = findViewById(R.id.tvRachaMasLarga);
        TextView tvPorcentajeAciertos = findViewById(R.id.tvPorcentajeAciertos);
        TextView tvPromedioPuntaje = findViewById(R.id.tvPromedioPuntaje);
        LinearLayout layoutHistorial = findViewById(R.id.layoutHistorial);

        // Datos del jugador
        tvJugador.setText("Jugador: " + gameData.getNombre());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy - hh:mm a", Locale.getDefault());
        tvInicioSesion.setText("Inicio: " + sdf.format(new Date(gameData.getHoraInicio())));

        // Estadísticas
        tvCantidadPartidas.setText("Cantidad de Partidas: " + gameData.getCantidadPartidas());
        tvRachaMasLarga.setText("Racha más larga de aciertos: " + gameData.getRachaMasLargaGlobal());
        tvPorcentajeAciertos.setText("Preguntas acertadas: " +
                String.format(Locale.getDefault(), "%.0f%%", gameData.getPorcentajeAciertos()));
        tvPromedioPuntaje.setText("Promedio de puntaje: " +
                String.format(Locale.getDefault(), "%.2f", gameData.getPromedioPuntaje()));

        // Historial de partidas
        List<GameData.Partida> historial = gameData.getHistorialPartidas();
        SimpleDateFormat sdfHora = new SimpleDateFormat("hh:mm a", Locale.getDefault());

        for (int i = 0; i < historial.size(); i++) {
            GameData.Partida partida = historial.get(i);
            TextView tv = new TextView(this);
            tv.setPadding(0, 8, 0, 8);
            tv.setTextSize(14);

            if (partida.isEnCurso()) {
                // Partida en curso
                tv.setText("Juego " + (i + 1) + ":    " +
                        partida.getDificultad() + " | Inicio: " +
                        sdfHora.format(new Date(partida.getHoraInicioPartida())) +
                        " | En curso");
                tv.setTextColor(Color.parseColor("#FF9800")); // naranja
            } else if (partida.isCancelada()) {
                // Partida cancelada
                tv.setText("Juego " + (i + 1) + ":    Canceló");
                tv.setTextColor(Color.GRAY);
            } else {
                // Partida terminada
                String texto = "Juego " + (i + 1) + ":    " +
                        partida.getDificultad() + " | Tiempo: " +
                        partida.getTiempoPartida() + "s | Pistas: " +
                        partida.getPistasUsadas() + " | Puntaje: " +
                        partida.getPuntaje();
                tv.setText(texto);

                if (partida.getPuntaje() >= 0) {
                    tv.setTextColor(Color.parseColor("#4CAF50")); // verde
                } else {
                    tv.setTextColor(Color.parseColor("#F44336")); // rojo
                }
            }

            layoutHistorial.addView(tv);
        }

        if (historial.isEmpty()) {
            TextView tvVacio = new TextView(this);
            tvVacio.setText("No hay partidas registradas aún");
            tvVacio.setTextColor(Color.GRAY);
            layoutHistorial.addView(tvVacio);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}