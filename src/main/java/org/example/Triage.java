package org.example;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Triage {

    // Colas por prioridad
    private final Queue<Paciente> colaRojo = new LinkedList<>();
    private final Queue<Paciente> colaAmarillo = new LinkedList<>();
    private final Queue<Paciente> colaVerde = new LinkedList<>();

    // Historial de atendidos (para deshacer)
    private final Deque<Paciente> historial = new ArrayDeque<>();

    // =========================
    // 1. Registrar paciente
    // =========================
    public void registrarPaciente(String nombre, int prioridad) {
        if (prioridad < 1 || prioridad > 3) {
            System.out.println("Prioridad inválida. Use 1 (rojo), 2 (amarillo) o 3 (verde).");
            return;
        }

        Paciente paciente = new Paciente(nombre, prioridad);

        switch (prioridad) {
            case 1 -> colaRojo.add(paciente);
            case 2 -> colaAmarillo.add(paciente);
            case 3 -> colaVerde.add(paciente);
        }

        System.out.println("Registrado: " + paciente);
    }

    // =========================
    // 2. Ver siguiente paciente
    // =========================
    public Paciente verSiguiente() {
        if (!colaRojo.isEmpty()) return colaRojo.peek();
        if (!colaAmarillo.isEmpty()) return colaAmarillo.peek();
        if (!colaVerde.isEmpty()) return colaVerde.peek();
        return null;
    }

    // =========================
    // 3. Atender paciente
    // =========================
    public Paciente atender() {
        Paciente siguiente = verSiguiente();
        if (siguiente == null) {
            System.out.println("No hay pacientes en espera.");
            return null;
        }

        Paciente atendido;

        // Se saca de la cola correcta (triage)
        switch (siguiente.getPrioridad()) {
            case 1 -> atendido = colaRojo.poll();
            case 2 -> atendido = colaAmarillo.poll();
            default -> atendido = colaVerde.poll();
        }

        // Guardar en historial para poder deshacer
        historial.push(atendido);

        System.out.println("Atendiendo a: " + atendido);
        return atendido;
    }

    // =========================
    // EXTRA: Deshacer última atención
    // =========================
    public void deshacerUltimaAtencion() {
        if (historial.isEmpty()) {
            System.out.println("No hay atenciones para deshacer.");
            return;
        }

        Paciente paciente = historial.pop();
        // Reinserta respetando prioridad (con nueva hora de llegada)
        registrarPaciente(paciente.getNombre(), paciente.getPrioridad());
        System.out.println("Se ha reintegrado al triage a: " + paciente.getNombre());
    }

    // =========================
    // 4. Mostrar contadores
    // =========================
    public void mostrarContadores() {
        System.out.println("----- CONTADORES -----");
        System.out.println("Rojo: " + colaRojo.size());
        System.out.println("Amarillo: " + colaAmarillo.size());
        System.out.println("Verde: " + colaVerde.size());
        System.out.println("----------------------");
    }

    // =========================
    // EXTRA: Reporte simple
    // =========================
    public void mostrarReporte() {
        System.out.println("\n===== REPORTE =====");

        System.out.println("\nPacientes en espera (ROJO):");
        mostrarLista(new ArrayList<>(colaRojo));

        System.out.println("\nPacientes en espera (AMARILLO):");
        mostrarLista(new ArrayList<>(colaAmarillo));

        System.out.println("\nPacientes en espera (VERDE):");
        mostrarLista(new ArrayList<>(colaVerde));

        System.out.println("\nPacientes ATENDIDOS (historial):");
        mostrarLista(new ArrayList<>(historial));

        System.out.println("======================\n");
    }

    private void mostrarLista(List<Paciente> lista) {
        if (lista.isEmpty()) {
            System.out.println("  (ninguno)");
            return;
        }
        for (Paciente p : lista) {
            System.out.println("  - " + p);
        }
    }
}

