/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
public class Estudiante {
    public static void main(String[] args) {
        double[] calificaciones = new double[] {4, 5, 1.5, 2.4};
        Estudiante estudiante = new Estudiante("Sharik Rojas", "ADSO", calificaciones);
        
        estudiante.aprobado();
    }
    
    private String nombre;
    private String programa;
    private double[] listaCalificaciones;
    
    public Estudiante(String nombre, String programa, double listaCalificaciones []) {
        this.nombre = nombre;
        this.programa = programa;
        this.listaCalificaciones = listaCalificaciones;
    }
    
    public double prom() {
        double sumaNotas = 0;
        
        for (int i = 0; i < listaCalificaciones.length; i++) {
            sumaNotas += listaCalificaciones[i];
        }
        
        double prom = sumaNotas / listaCalificaciones.length;
        
        return prom;
    }
    
    public void aprobado() {
        if (prom() > 3) {
            System.out.println("El estudiante aprobó");
        } else {
            System.out.println("El estudiante no aprobó");
        }
    }
}
