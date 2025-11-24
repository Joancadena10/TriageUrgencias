package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Triage triage = new Triage();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("====================================");
            System.out.println("   SISTEMA DE TRIAGE - URGENCIAS");
            System.out.println("====================================");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Ver siguiente paciente");
            System.out.println("3. Atender siguiente paciente");
            System.out.println("4. Mostrar contadores por prioridad");
            System.out.println("5. Deshacer última atención");
            System.out.println("6. Ver reporte (atendidos y en espera)");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del paciente: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Prioridad (1 = rojo, 2 = amarillo, 3 = verde): ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Ingrese 1, 2 o 3: ");
                        scanner.next();
                    }
                    int prioridad = scanner.nextInt();
                    scanner.nextLine();

                    triage.registrarPaciente(nombre, prioridad);
                }

                case 2 -> {
                    Paciente siguiente = triage.verSiguiente();
                    if (siguiente == null) {
                        System.out.println("No hay pacientes en espera.");
                    } else {
                        System.out.println("Siguiente por atender: " + siguiente);
                    }
                }

                case 3 -> triage.atender();

                case 4 -> triage.mostrarContadores();

                case 5 -> triage.deshacerUltimaAtencion();

                case 6 -> triage.mostrarReporte();

                case 0 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opción no válida.");
            }

            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }
}
