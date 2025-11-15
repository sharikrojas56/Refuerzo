/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author user
 */
public class Edad {
    public static void main(String[]args){
        LocalDate fechaActual = LocalDate.now();
        
        Scanner Sc = new Scanner(System.in);
        System.out.print("Digite tu fecha de nacimiento \n");
        System.out.print("Digite el dia : ");
        int dia = Sc.nextInt();
        System.out.print("Digite el mes // En numero // :" );
        int mes = Sc.nextInt();
        System.out.print("Digite el año : ");
        int año = Sc.nextInt();
        
        
        System.out.print("Fecha de nacimiento : el "+dia+" del mes "+mes+" del año "+año+"\n");
        
        
        LocalDate fechaNacimiento = LocalDate.of(año,mes,dia);
        
         Period edad = Period.between(fechaNacimiento, fechaActual);
        
         System.out.print("Tu edad es : " +edad.getYears()+" años ");
        
    }
}
