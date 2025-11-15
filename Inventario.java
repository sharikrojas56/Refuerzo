/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.refuerzo;
import java.util.ArrayList;
/**
 *
 * @author user
 */


public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public static void main(String[] args) {

        Producto producto1 = new Producto("Coca Cola", 4000, 1);
        Producto producto2 = new Producto("Galletas festival x6 und", 1200, 1);
        
        Inventario inventario = new Inventario();
        
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        
        inventario.buscarProducto("Coca Cola");
        
        inventario.calcularValorTotal();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void buscarProducto(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Producto encontrado!");
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Precio: " + producto.getPrecio());
                System.out.println("Cant: " + producto.getCant());
                return;
            }
        }
        System.out.println("Producto NO encontrado");
    }

    public void calcularValorTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.getPrecio() * producto.getCant();
        }

        System.out.println("El valor total es: " + total);
    }
}



class Producto {

    private String nombre;
    private double precio;
    private int cant;

    public Producto(String nombre, double precio, int cant) {
        this.nombre = nombre;
        this.precio = precio;
        this.cant = cant;
    }