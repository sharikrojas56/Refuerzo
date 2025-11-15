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
public class Notas {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    
     
    System.out.println("Ingrese la cantidad de estudiantes");
        int cantEst = sc.nextInt();

        System.out.println("Ingrese la cantidad de notas");
        int cantNotas = sc.nextInt();

        int[] notas;
        notas = new int[cantNotas];
        int[] prom;
        prom = new int[cantEst];

        for (int i = 0; i < cantEst; i++) {
            int suma = 0;
            for (int j = 0; j < cantNotas; j++) {
                System.out.println("digite la nota " + (j + 1) + " del " + (i + 1) + " estudiante");
                int nota = sc.nextInt();
                notas[j] = nota;
                suma += nota;
            }
            prom[i] = suma / cantNotas;
        }
        int sumaTotal = 0;
        for (int i = 0; i < cantEst; i++) {
            sumaTotal += prom[i];
            System.out.println("Promedio "+i+": "+prom[i]);
        }
        int promTotal;
        promTotal = sumaTotal / cantEst;
        int contador = 0;
        for (int i = 0; i < cantEst; i++) {
            if (prom[i] > promTotal) {
                contador += 1;
            }
        }
        System.out.println("El promedio en total del salon fue: " + promTotal + " y la cantidad de " + contador + " estudiantes tienen un promedio mayor a este");
    }   
        
}
