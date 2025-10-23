/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.condicional;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class Punto3 {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total;

        System.out.print("Ingrese el valor de la compra: ");
        total = sc.nextDouble();

        if (total > 100000)
            total = total * 0.9;

        System.out.println("Total a pagar: " + total);
    }


}
