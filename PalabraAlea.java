/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author user
 */
public class PalabraAlea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] palabras = {"computador", "java", "programacion", "teclado", "sena", "internet"};
        String palabra = palabras[r.nextInt(palabras.length)];

        char[] progreso = new char[palabra.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int intentos = 6;

        while (intentos > 0) {
            System.out.println("Palabra: " + String.valueOf(progreso));
            System.out.println("Intentos restantes: " + intentos);
            System.out.print("Ingrese una letra: ");
            char letra = sc.next().toLowerCase().charAt(0);

            boolean acierto = false;
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra && progreso[i] == '_') {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                intentos--;
            }

            if (String.valueOf(progreso).equals(palabra)) {
                System.out.println("Ganaste :) La palabra era: " + palabra);
                return;
            }
        }

        System.out.println("Perdiste :( La palabra era: " + palabra);
    }
}
