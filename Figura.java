/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

/**
 *
 * @author user
 */
public class Figura {
    
    public double calcularArea() {
        return 0;
    }
    public static void main(String[] args) {

        Figura f1 = new Cuadrado(5);
        Figura f2 = new Circulo(3);
        Figura f3 = new Triangulo(4, 6);

        System.out.println("Area del cuadrado: " + f1.calcularArea());
        System.out.println("Area del circulo: " + f2.calcularArea());
        System.out.println("Area del triangulo: " + f3.calcularArea());
    }
}

class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}


