/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class Planificador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Planificador plan = new Planificador();
        int opcion;

        do {
            System.out.println("\n1. Agregar tarea");
            System.out.println("2. Completar tarea");
            System.out.println("3. Listar pendientes");
            System.out.println("4. Listar completadas");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Prioridad (1-5): ");
                int prioridad = sc.nextInt();
                plan.agregarTarea(new Tarea(nombre, prioridad));
            }

            if (opcion == 2) {
                System.out.print("Nombre de la tarea a completar: ");
                String nombre = sc.nextLine();
                plan.completarTarea(nombre);
            }

            if (opcion == 3) {
                plan.listarPendientes();
            }

            if (opcion == 4) {
                plan.listarCompletadas();
            }

        } while (opcion != 5);
    }
}

class Tarea {
    private String nombre;
    private int prioridad;
    private boolean completada;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public void completar() {
        completada = true;
    }
}

class Plan {
    private ArrayList<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equalsIgnoreCase(nombre)) {
                t.completar();
                System.out.println("Tarea completada.");
                return;
            }
        }
        System.out.println("No existe esa tarea.");
    }

    public void listarPendientes() {
        System.out.println("\nTareas pendientes:");
        for (Tarea t : tareas) {
            if (!t.estaCompletada()) {
                System.out.println("- " + t.getNombre() + " (prioridad " + t.getPrioridad() + ")");
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("\nTareas completadas:");
        for (Tarea t : tareas) {
            if (t.estaCompletada()) {
                System.out.println("- " + t.getNombre());
            }
        }
    }
}

