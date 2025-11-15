/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
public class Persona {
    
    
    private String nombre;
    private int edad;
    private int identificacion;
    
    
    public static void main(String[] args) {
        Persona persona1 = new Persona("Sharik Rojas", 17, 1081155289);
        
        persona1.mayorDeEdad();
    }
    
    public Persona(String nombre, int edad, int identificacion) {
    this.nombre = nombre;
    this.edad = edad;
    this.identificacion = identificacion;
    }
    
    public void mayorDeEdad() {
        if (edad >= 18) {
            System.out.println("La persona es mayor de edad.");
        } else {
            System.out.println("La persona no es mayor de edad.");
        }
    }
}
