/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class Colas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese la cant de clientes: ");
        int cant = sc.nextInt();

        Queue<Integer> cola = new LinkedList<>();

        for (int i = 0; i < cant; i++) {
            cola.add(random.nextInt(6) + 1);
        }

        int tiempoTotal = 0;

        int cliente = 1;
        while (!cola.isEmpty()) {
            int tiempoAtencion = cola.poll();
            tiempoTotal += tiempoAtencion;
            System.out.println("Cliente " + cliente + ": tiempo de atención = " + tiempoAtencion + " minutos");
            cliente++;
        }

        double prom = (double) tiempoTotal / cant;

        System.out.println("Tiempo total de atención: " + tiempoTotal + " minutos");
        System.out.println("Tiempo promedio por cliente: " + prom);
    }
}

