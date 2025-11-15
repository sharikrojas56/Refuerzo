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
public class NumPrimo {



    public static boolean esPrimo(int numero) {
        if (numero < 2) {
            return false;
        }

  
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Ingrese el numero inicial : ");
        int inicio = sc.nextInt();

        System.out.print("Ingrese el numero final : ");
        int fin = sc.nextInt();

        System.out.println("\nNumeros primos entre " + inicio + " y " + fin + ":");

       
        for (int num = inicio; num <= fin; num++) {
            if (esPrimo(num)) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}


