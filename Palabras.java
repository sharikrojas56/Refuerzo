/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class Palabras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese la oracion:");
        String oracion = scanner.nextLine();
        
        String[] palabras = oracion.split(" ");
        
        int cont = 0;
        
        for (int i = 0; i < palabras.length; i++) {
            cont += palabras[i].length();
        }
        
        double prom = (double)cont / (double)palabras.length;
        
        System.out.println("La oracion tiene "+palabras.length+" palabras");
        System.out.println("El longitud promedio por palabra es de "+prom);
    }
}
