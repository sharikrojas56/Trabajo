/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.secuencial;
 import java.util.Scanner;
/**
 *
 * @author user
 */
public class punto4 {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio, total;

        System.out.print("Ingrese el precio del producto: ");
        precio = sc.nextDouble();

        total = precio + (precio * 0.19);
        System.out.println("El valor con IVA es: " + total);
    }
}
