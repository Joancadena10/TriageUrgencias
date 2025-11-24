package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Paciente {

    private final String nombre;
    private final int prioridad; // 1 = rojo, 2 = amarillo, 3 = verde
    private final LocalDateTime horaLlegada;

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.horaLlegada = LocalDateTime.now();
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public LocalDateTime getHoraLlegada() {
        return horaLlegada;
    }

    @Override
    public String toString() {
        String color;
        switch (prioridad) {
            case 1 -> color = "ROJO";
            case 2 -> color = "AMARILLO";
            default -> color = "VERDE";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return nombre + " (" + color + ") - Llegada: " + horaLlegada.format(formatter);
    }
}
