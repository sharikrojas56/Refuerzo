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
public class Contraseña {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        boolean condicion = true;
        
        do {
            System.out.println("Ingrese la contraseña:");
            String contraseña = scanner.nextLine();
            
            boolean[] contenido = {false, false, false, false};
            
            for (int i = 0; i < contraseña.length(); i++) {
                if (contraseña.length() >= 8 && contenido[0] == false) {
                    contenido[0] = true;
                }
                if (Character.isUpperCase(contraseña.charAt(i)) && contenido[1] == false) {
                    contenido[1] = true;
                }
                if (Character.isLowerCase(contraseña.charAt(i)) && contenido[2] == false) {
                    contenido[2] = true;
                }
                if (Character.isDigit(contraseña.charAt(i)) && contenido[3] == false) {
                    contenido[3] = true;
                }
            }
            
            if (contenido[0] && contenido[1] && contenido[2] && contenido[3]) {
                condicion = false;
                System.out.println("La contraseña cumple con los requisitos!");
            } else {
                System.out.println("La contraseña no cumple con los requisitos!");
            }
        } while (condicion == true);
    }
}
