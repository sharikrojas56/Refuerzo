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
public class Adivinar {
   
    public static void main(String[] args) {

        int num = (int)(Math.random() * 100) + 1;
        int numuser = 0;

        Scanner Sc = new Scanner(System.in);

        while (num != numuser) {
            System.out.println("Digite un numero que creas que es el que elegi:");
            numuser = Sc.nextInt();

            if (num > numuser) {
                System.out.println("El numero secreto es mayor");
            } else if (num < numuser) {
                System.out.println("El numero secreto es menor");
            } else {
                System.out.println("Adivinaste el numero!");
            }
        }
    }
}


      

        

