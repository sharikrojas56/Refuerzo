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
public class Amigos {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();

        int suma1 = sumaDivisores(n1);
        int suma2 = sumaDivisores(n2);

        if (suma1 == n2 && suma2 == n1) {
            System.out.println(n1 + " y " + n2 + " son números amigos.");
        } else {
            System.out.println(n1 + " y " + n2 + " no son números amigos.");
        }
    }

    public static int sumaDivisores(int n) {
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                suma += i;
            }
        }
        return suma;
    }
}

