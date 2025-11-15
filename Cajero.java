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
public class Cajero {
     public static void main(String[] args) {
        double saldoInicial = 5000000;
        
        Scanner scanner = new Scanner(System.in);
        
        boolean conditional = true;
        
        while (conditional == true) {
            System.out.println("Elija alguna de las siguientes opciones:");
            System.out.println("(1) Depositar");
            System.out.println("(2) Retirar");
            System.out.println("(3) Consultar saldo");
            System.out.println("(4) Salir");
            
            int opcion = scanner.nextInt();
            
            if (opcion == 1) {
                System.out.println("¿Cuánto desea depositar?");
                double deposito = scanner.nextDouble();
                
                saldoInicial += deposito;
                
                System.out.println("Deposito hecho correctamente!");
            }
            if (opcion == 2) {
                System.out.println("¿Cuánto desea retirar?");
                double retiro = scanner.nextDouble();
                
                saldoInicial -= retiro;
                
                System.out.println("Retiro hecho correctamente!");
            }
            if (opcion == 3) {
                System.out.println("Saldo actual: "+saldoInicial);
            }
            if (opcion == 4) {
                conditional = false;
            }
        }
    }
    
}

