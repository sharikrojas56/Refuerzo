/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
public class Vehiculo {
    
      private String marca;
    private String modelo;
    private int velocidad;
    
    
    public static void main(String[] args) {
        Vehiculo moto = new Vehiculo("DR", "150", 80);
        
        moto.acelerar();
        moto.acelerar();
        moto.frenar();
    }
    
  
    
    public Vehiculo(String marca, String modelo, int velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
    }

    public void acelerar() {
        velocidad += 20;
        System.out.println("La velocidad aceleró a "+velocidad);
    }

    public void frenar() {
        velocidad -= 40;
        System.out.println("La velocidad disminuyó a "+velocidad);
    }
}
