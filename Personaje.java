/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
public class Personaje {
  

    public static void main(String[] args) {
        
    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void atacar(Personaje objetivo) {
        objetivo.vida -= poder;
        if (objetivo.vida < 0) {
            objetivo.vida = 0;
        }
        System.out.println(nombre + " atacó a " + objetivo.nombre + ". Vida restante de " + objetivo.nombre + ": " + objetivo.vida);
    
    
        Personaje p1 = new Personaje("Caballero", 100, 20);
        Personaje p2 = new Personaje("Mago", 80, 25);

        while (p1.getVida() > 0 && p2.getVida() > 0) {
            p1.atacar(p2);
            if (p2.getVida() <= 0) break;
            p2.atacar(p1);
        }

        if (p1.getVida() > 0) {
            System.out.println(p1.getNombre() + " ganó la batalla.");
        } else {
            System.out.println(p2.getNombre() + " ganó la batalla.");
        }
    }


  
}


