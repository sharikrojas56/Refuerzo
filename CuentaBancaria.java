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
public class CuentaBancaria {
    private double saldo;
    private String titular;
    private int numeroCuenta;
    
    Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
      
        CuentaBancaria Nequi = new CuentaBancaria(41000000, "Sharik Rojas", 1234);
        
        Nequi.depositarSaldo();
        Nequi.retirarSaldo();
        Nequi.mostrarSaldo();
    }
    
    
    public CuentaBancaria(double saldo, String titular, int numeroCuenta) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
    }
    
    public void depositarSaldo() {
        System.out.println("¿Cuanto desea depositar?");
        double deposito = scanner.nextDouble();
        saldo += deposito;
    }
    
    public void retirarSaldo() {
        System.out.println("¿Cuanto desea retirar?");
        double retiro = scanner.nextDouble();
        saldo -= retiro;
    }
    
    public void mostrarSaldo() {
        System.out.println("Saldo actual: "+saldo);
    }
}
