package com.example.lab1_artemisquiz;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GameData {

    private static GameData instance;

    private String nombre;
    private long horaInicio;
    private List<Partida> historialPartidas;

    private GameData() {
        historialPartidas = new ArrayList<>();
    }

    public static GameData getInstance() {
        if (instance == null) {
            instance = new GameData();
        }
        return instance;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public long getHoraInicio() { return horaInicio; }
    public void setHoraInicio(long horaInicio) { this.horaInicio = horaInicio; }

    public List<Partida> getHistorialPartidas() { return historialPartidas; }

    public void agregarPartida(Partida partida) {
        historialPartidas.add(partida);
    }

    public int getCantidadPartidas() { return historialPartidas.size(); }

    // Calcular racha más larga en tiempo real
    public int getRachaMasLargaGlobal() {
        int rachaMasLarga = 0;
        for (Partida p : historialPartidas) {
            if (!p.isCancelada() && !p.isEnCurso()) {
                if (p.getRachaMasLarga() > rachaMasLarga) {
                    rachaMasLarga = p.getRachaMasLarga();
                }
            }
        }
        return rachaMasLarga;
    }

    // Calcular porcentaje en tiempo real
    public double getPorcentajeAciertos() {
        int totalRespondidas = 0;
        int totalCorrectas = 0;
        for (Partida p : historialPartidas) {
            if (!p.isCancelada() && !p.isEnCurso()) {
                totalRespondidas += 5;
                totalCorrectas += p.getRespuestasCorrectas();
            }
        }
        if (totalRespondidas == 0) return 0;
        return (totalCorrectas * 100.0) / totalRespondidas;
    }

    // Calcular promedio en tiempo real
    public double getPromedioPuntaje() {
        int partidasTerminadas = 0;
        int sumaPuntaje = 0;
        for (Partida p : historialPartidas) {
            if (!p.isCancelada() && !p.isEnCurso()) {
                partidasTerminadas++;
                sumaPuntaje += p.getPuntaje();
            }
        }
        if (partidasTerminadas == 0) return 0;
        return (double) sumaPuntaje / partidasTerminadas;
    }

    // Clase interna para cada partida
    public static class Partida implements Serializable {
        private String dificultad;
        private long tiempoPartida;
        private int pistasUsadas;
        private int puntaje;
        private boolean cancelada;
        private int respuestasCorrectas;
        private int rachaMasLarga;
        private long horaInicioPartida;
        private boolean enCurso;

        public Partida(String dificultad, long horaInicioPartida) {
            this.dificultad = dificultad;
            this.horaInicioPartida = horaInicioPartida;
            this.cancelada = false;
            this.enCurso = true;
            this.respuestasCorrectas = 0;
            this.rachaMasLarga = 0;
            this.pistasUsadas = 0;
            this.puntaje = 0;
            this.tiempoPartida = 0;
        }

        public String getDificultad() { return dificultad; }
        public long getTiempoPartida() { return tiempoPartida; }
        public void setTiempoPartida(long tiempoPartida) { this.tiempoPartida = tiempoPartida; }
        public int getPistasUsadas() { return pistasUsadas; }
        public void setPistasUsadas(int pistasUsadas) { this.pistasUsadas = pistasUsadas; }
        public int getPuntaje() { return puntaje; }
        public void setPuntaje(int puntaje) { this.puntaje = puntaje; }
        public boolean isCancelada() { return cancelada; }
        public void setCancelada(boolean cancelada) { this.cancelada = cancelada; }
        public int getRespuestasCorrectas() { return respuestasCorrectas; }
        public void setRespuestasCorrectas(int respuestasCorrectas) { this.respuestasCorrectas = respuestasCorrectas; }
        public int getRachaMasLarga() { return rachaMasLarga; }
        public void setRachaMasLarga(int rachaMasLarga) { this.rachaMasLarga = rachaMasLarga; }
        public long getHoraInicioPartida() { return horaInicioPartida; }
        public boolean isEnCurso() { return enCurso; }
        public void setEnCurso(boolean enCurso) { this.enCurso = enCurso; }
    }
}