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
public class Tablas {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Ingrese el numero");
    int num = sc.nextInt();
    
    for(int i = 1; i <= 10; i++){ 
        int multi = num * i;
        
        System.out.println( num + " X " +i+ " = " +multi);
        
    }
    }
}
