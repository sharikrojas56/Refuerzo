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
public class MaxMin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese una cantidad:");
        int cant = scanner.nextInt();
        
        int[] num = new int[cant];
        
        for (int i = 0; i < cant; i++) {
            System.out.println("Ingrese el numero "+(i+1)+":");
            num[i] = scanner.nextInt();
        }
        
        int mayor = num[0];
        int menor = num[0];
        
        for (int i = 1; i < cant; i++) {
            mayor = Math.max(mayor, num[i]);
            menor = Math.min(menor, num[i]);
        }
        
        System.out.println("El mayor es: "+mayor);
        System.out.println("El menor es: "+menor);
    }
    
}
