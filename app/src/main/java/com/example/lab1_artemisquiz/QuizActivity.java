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
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvDificultad, tvPuntaje, tvPregunta, tvPuntajePregunta;
    private Button btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4;
    private Button btnAnterior, btnSiguiente;
    private TextView btnPista;

    private String dificultad;
    private List<Pregunta> preguntas;
    private int preguntaActual = 0;
    private int puntajeTotal = 0;

    private int[] respuestasUsuario;
    private int[] puntajePorPregunta;
    private boolean[] pistaUsada;
    private int pistasUsadasTotal = 0;
    private int rachaActual = 0;
    private int rachaMasLargaPartida = 0;
    private int respuestasCorrectasPartida = 0;
    private int[][] ordenOpciones;

    private GameData.Partida partidaActual;
    private long tiempoInicioPartida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // App Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("ArtemisQuiz");
        }

        // Recibir dificultad
        dificultad = getIntent().getStringExtra("dificultad");

        // Vincular vistas
        tvDificultad = findViewById(R.id.tvDificultad);
        tvPuntaje = findViewById(R.id.tvPuntaje);
        tvPregunta = findViewById(R.id.tvPregunta);
        tvPuntajePregunta = findViewById(R.id.tvPuntajePregunta);
        btnOpcion1 = findViewById(R.id.btnOpcion1);
        btnOpcion2 = findViewById(R.id.btnOpcion2);
        btnOpcion3 = findViewById(R.id.btnOpcion3);
        btnOpcion4 = findViewById(R.id.btnOpcion4);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnPista = findViewById(R.id.btnPista);

        tvDificultad.setText(dificultad);

        // Registrar partida en curso
        tiempoInicioPartida = System.currentTimeMillis();
        partidaActual = new GameData.Partida(dificultad, tiempoInicioPartida);
        GameData.getInstance().agregarPartida(partidaActual);

        // Crear preguntas
        crearPreguntas();

        // Inicializar estados - TODO RESETEADO
        puntajeTotal = 0;
        rachaActual = 0;
        rachaMasLargaPartida = 0;
        respuestasCorrectasPartida = 0;
        pistasUsadasTotal = 0;
        preguntaActual = 0;

        respuestasUsuario = new int[5];
        puntajePorPregunta = new int[5];
        pistaUsada = new boolean[5];
        Arrays.fill(respuestasUsuario, -1);

        ordenOpciones = new int[5][4];
        for (int i = 0; i < 5; i++) {
            List<Integer> indices = new ArrayList<>();
            indices.add(0);
            indices.add(1);
            indices.add(2);
            indices.add(3);
            Collections.shuffle(indices);
            for (int j = 0; j < 4; j++) {
                ordenOpciones[i][j] = indices.get(j);
            }
        }

        mostrarPregunta();

        // Clicks
        btnOpcion1.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { responder(0); }
        });
        btnOpcion2.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { responder(1); }
        });
        btnOpcion3.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { responder(2); }
        });
        btnOpcion4.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { responder(3); }
        });

        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (preguntaActual > 0) {
                    preguntaActual--;
                    mostrarPregunta();
                }
            }
        });

        btnSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (preguntaActual < 4) {
                    preguntaActual++;
                    mostrarPregunta();
                } else {
                    irAResultados();
                }
            }
        });

        btnPista.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { usarPista(); }
        });
    }

    // Menú superior
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_quiz, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            // Botón ← cancela la partida y regresa a selección de dificultad
            cancelarPartida();
            finish();
            return true;
        } else if (id == R.id.action_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void cancelarPartida() {
        partidaActual.setCancelada(true);
        partidaActual.setEnCurso(false);
    }

    private void crearPreguntas() {
        List<Pregunta> todasPreguntas = new ArrayList<>();

        // FÁCILES
        todasPreguntas.add(new Pregunta("¿Cuál es el nombre del cohete del programa Artemis?",
                new String[]{"SLS", "Falcon 9", "Saturn V", "Delta IV"}, 0, "Fácil"));
        todasPreguntas.add(new Pregunta("¿A qué cuerpo celeste se dirige el programa Artemis?",
                new String[]{"La Luna", "Marte", "Venus", "Júpiter"}, 0, "Fácil"));
        todasPreguntas.add(new Pregunta("¿Qué agencia lidera el programa Artemis?",
                new String[]{"NASA", "ESA", "SpaceX", "JAXA"}, 0, "Fácil"));
        todasPreguntas.add(new Pregunta("¿En qué año se lanzó Artemis I?",
                new String[]{"2022", "2020", "2023", "2019"}, 0, "Fácil"));
        todasPreguntas.add(new Pregunta("¿Cómo se llama la cápsula tripulada de Artemis?",
                new String[]{"Orion", "Dragon", "Starliner", "Soyuz"}, 0, "Fácil"));
        todasPreguntas.add(new Pregunta("¿Artemis I llevó tripulación a bordo?",
                new String[]{"No, fue no tripulada", "Sí, 2 astronautas", "Sí, 4 astronautas", "Sí, 1 astronauta"}, 0, "Fácil"));

        // DIFÍCILES
        todasPreguntas.add(new Pregunta("¿Cuál es la principal diferencia entre Artemis I y Artemis II?",
                new String[]{"Artemis II lleva tripulación", "Artemis II usa otro cohete", "Artemis II orbita Marte", "Artemis II lleva carga comercial"}, 0, "Difícil"));
        todasPreguntas.add(new Pregunta("¿Qué estación espacial se planea construir en órbita lunar?",
                new String[]{"Gateway", "Mir 2", "Tiangong", "Freedom"}, 0, "Difícil"));
        todasPreguntas.add(new Pregunta("¿Qué empresa desarrolla el módulo de aterrizaje lunar para Artemis?",
                new String[]{"SpaceX", "Boeing", "Blue Origin", "Lockheed Martin"}, 0, "Difícil"));
        todasPreguntas.add(new Pregunta("¿En qué región de la Luna planea aterrizar Artemis III?",
                new String[]{"Polo sur", "Polo norte", "Mar de la Tranquilidad", "Cráter Copérnico"}, 0, "Difícil"));
        todasPreguntas.add(new Pregunta("¿Cuántos segmentos tiene cada propulsor sólido del SLS?",
                new String[]{"5", "3", "4", "7"}, 0, "Difícil"));
        todasPreguntas.add(new Pregunta("¿Qué sistema protege a la tripulación durante el lanzamiento?",
                new String[]{"Launch Abort System", "Emergency Ejection", "Crew Escape Tower", "Abort Motor Only"}, 0, "Difícil"));

        preguntas = new ArrayList<>();
        if (dificultad.equals("Aleatorio")) {
            preguntas.addAll(todasPreguntas);
        } else {
            for (Pregunta p : todasPreguntas) {
                if (p.getDificultad().equals(dificultad)) {
                    preguntas.add(p);
                }
            }
        }

        Collections.shuffle(preguntas);
        if (preguntas.size() > 5) {
            preguntas = new ArrayList<>(preguntas.subList(0, 5));
        }
    }

    private void mostrarPregunta() {
        Pregunta p = preguntas.get(preguntaActual);
        String[] opciones = p.getOpciones();

        tvPregunta.setText((preguntaActual + 1) + ". " + p.getEnunciado());
        tvPuntaje.setText(String.valueOf(puntajeTotal));

        Button[] botones = {btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4};
        for (int i = 0; i < 4; i++) {
            int indiceReal = ordenOpciones[preguntaActual][i];
            botones[i].setText(opciones[indiceReal]);
            botones[i].setEnabled(true);
            botones[i].setVisibility(View.VISIBLE);
            botones[i].setBackgroundColor(Color.parseColor("#E0E0E0"));
        }

        if (respuestasUsuario[preguntaActual] != -1) {
            deshabilitarOpciones();
            mostrarResultadoPregunta();
        }

        if (pistaUsada[preguntaActual]) {
            ocultarOpcionesPista();
        }

        btnAnterior.setEnabled(preguntaActual > 0);

        if (preguntaActual == 4 && respuestasUsuario[preguntaActual] != -1) {
            btnSiguiente.setText("Finalizar");
            btnSiguiente.setEnabled(true);
        } else {
            btnSiguiente.setText("Siguiente");
            btnSiguiente.setEnabled(respuestasUsuario[preguntaActual] != -1);
        }

        btnPista.setEnabled(!pistaUsada[preguntaActual]
                && respuestasUsuario[preguntaActual] == -1
                && pistasUsadasTotal < 3);

        if (btnPista.isEnabled()) {
            btnPista.setBackgroundResource(R.drawable.bg_pista);
        } else {
            btnPista.setBackgroundColor(Color.parseColor("#BDBDBD"));
        }

        if (respuestasUsuario[preguntaActual] != -1) {
            tvPuntajePregunta.setVisibility(View.VISIBLE);
            int pts = puntajePorPregunta[preguntaActual];
            tvPuntajePregunta.setText((pts >= 0 ? "+" : "") + pts);
            tvPuntajePregunta.setTextColor(pts >= 0 ?
                    Color.parseColor("#4CAF50") : Color.parseColor("#F44336"));
        } else {
            tvPuntajePregunta.setVisibility(View.GONE);
        }
    }

    private void responder(int posicionBoton) {
        if (respuestasUsuario[preguntaActual] != -1) return;

        Pregunta p = preguntas.get(preguntaActual);
        int indiceReal = ordenOpciones[preguntaActual][posicionBoton];
        respuestasUsuario[preguntaActual] = posicionBoton;

        boolean esCorrecta = (indiceReal == p.getRespuestaCorrecta());

        if (esCorrecta) respuestasCorrectasPartida++;

        // Puntaje base según dificultad
        int puntajeBase;
        if (p.getDificultad().equals("Fácil")) {
            puntajeBase = esCorrecta ? 2 : -3;
        } else {
            puntajeBase = esCorrecta ? 4 : -6;
        }

        // Calcular racha
        int bonusRacha = 0;

        if (esCorrecta) {
            if (rachaActual > 0) {
                // Ya tenía aciertos consecutivos, sumar bonus
                bonusRacha = rachaActual;
                rachaActual++;
            } else {
                // Primera correcta (venía de error o inicio)
                rachaActual = 1;
                // No hay bonus en la primera
            }
        } else {
            if (rachaActual < 0) {
                // Ya tenía errores consecutivos, sumar penalización
                bonusRacha = rachaActual;
                rachaActual--;
            } else {
                // Primer error (venía de acierto o inicio)
                rachaActual = -1;
                // No hay bonus en el primero
            }
        }

        // Racha más larga de aciertos para estadísticas
        if (rachaActual > rachaMasLargaPartida) {
            rachaMasLargaPartida = rachaActual;
        }

        int puntajeEstaPregunta = puntajeBase + bonusRacha;
        puntajePorPregunta[preguntaActual] = puntajeEstaPregunta;
        puntajeTotal += puntajeEstaPregunta;

        deshabilitarOpciones();
        mostrarResultadoPregunta();
        mostrarPregunta();
    }

    private void deshabilitarOpciones() {
        btnOpcion1.setEnabled(false);
        btnOpcion2.setEnabled(false);
        btnOpcion3.setEnabled(false);
        btnOpcion4.setEnabled(false);
    }

    private void mostrarResultadoPregunta() {
        Pregunta p = preguntas.get(preguntaActual);
        Button[] botones = {btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4};

        for (int i = 0; i < 4; i++) {
            int indiceReal = ordenOpciones[preguntaActual][i];
            if (indiceReal == p.getRespuestaCorrecta()) {
                botones[i].setBackgroundColor(Color.parseColor("#A5D6A7"));
            }
            if (i == respuestasUsuario[preguntaActual] && indiceReal != p.getRespuestaCorrecta()) {
                botones[i].setBackgroundColor(Color.parseColor("#EF9A9A"));
            }
        }
    }

    private void usarPista() {
        if (pistasUsadasTotal >= 3 || pistaUsada[preguntaActual]
                || respuestasUsuario[preguntaActual] != -1) {
            Toast.makeText(this, "No puedes usar pista aquí", Toast.LENGTH_SHORT).show();
            return;
        }

        pistaUsada[preguntaActual] = true;
        pistasUsadasTotal++;
        puntajeTotal -= 2;

        ocultarOpcionesPista();
        tvPuntaje.setText(String.valueOf(puntajeTotal));
        btnPista.setEnabled(false);
    }

    private void ocultarOpcionesPista() {
        Pregunta p = preguntas.get(preguntaActual);
        Button[] botones = {btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4};

        int ocultas = 0;
        for (int i = 0; i < 4 && ocultas < 2; i++) {
            int indiceReal = ordenOpciones[preguntaActual][i];
            if (indiceReal != p.getRespuestaCorrecta()) {
                botones[i].setVisibility(View.INVISIBLE);
                ocultas++;
            }
        }
    }

    private void irAResultados() {
        // Guardar datos de la partida
        long tiempoPartida = (System.currentTimeMillis() - tiempoInicioPartida) / 1000;
        partidaActual.setTiempoPartida(tiempoPartida);
        partidaActual.setPistasUsadas(pistasUsadasTotal);
        partidaActual.setPuntaje(puntajeTotal);
        partidaActual.setRespuestasCorrectas(respuestasCorrectasPartida);
        partidaActual.setRachaMasLarga(rachaMasLargaPartida);
        partidaActual.setEnCurso(false);

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("dificultad", dificultad);
        intent.putExtra("puntajeTotal", puntajeTotal);
        startActivity(intent);
        finish();
    }
}