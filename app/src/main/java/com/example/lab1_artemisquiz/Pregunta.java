package com.example.lab1_artemisquiz;

import java.io.Serializable;

public class Pregunta implements Serializable {

    private String enunciado;
    private String[] opciones;
    private int respuestaCorrecta; // índice de la opción correcta (0-3)
    private String dificultad;     // "Fácil" o "Difícil"

    public Pregunta(String enunciado, String[] opciones, int respuestaCorrecta, String dificultad) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
        this.dificultad = dificultad;
    }

    public String getEnunciado() { return enunciado; }
    public String[] getOpciones() { return opciones; }
    public int getRespuestaCorrecta() { return respuestaCorrecta; }
    public String getDificultad() { return dificultad; }
}