/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
abstract class Animal{
     public static void main(String[] args) {
        Perro Mono = new Perro();
        Gato Morphy = new Gato();
        
        Mono.hacerSonido();
        Morphy.hacerSonido();
    }
    

    public void hacerSonido() {}
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }
}
