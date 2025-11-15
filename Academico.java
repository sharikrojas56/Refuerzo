/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Academico {
    public class Docente {
    private String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

public class Estudiante {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}


public class Curso {
    private String nombreCurso;
    private Docente docente;
    private ArrayList<Estudiante> estudiantes;

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void mostrarEstudiantes() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Docente: " + docente.getNombre());
        System.out.println("Listado de estudiantes:");
        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.getNombre());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Docente docente = new Docente("Profesor Matin");
        Curso curso = new Curso("Programación I", docente);

        curso.agregarEstudiante(new Estudiante("Jose"));
        curso.agregarEstudiante(new Estudiante("Carlos"));
        curso.agregarEstudiante(new Estudiante("Mendez"));

        curso.mostrarEstudiantes();
    }
}


}
