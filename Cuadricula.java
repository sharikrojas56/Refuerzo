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
public class Cuadricula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese filas: ");
        int filas = sc.nextInt();

        System.out.print("Ingrese columnas: ");
        int columnas = sc.nextInt();

        long caminos = contarCaminos(filas, columnas);
        System.out.println("Caminos posibles: " + caminos);
    }

    public static long contarCaminos(int filas, int columnas) {
        if (filas == 1 || columnas == 1) {
            return 1;
        }
        return contarCaminos(filas - 1, columnas) + contarCaminos(filas, columnas - 1);
    }
}


