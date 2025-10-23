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
public class punto5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, n2, n3, promedio;

        System.out.print("Ingrese la primera nota: ");
        n1 = sc.nextDouble();
        System.out.print("Ingrese la segunda nota: ");
        n2 = sc.nextDouble();
        System.out.print("Ingrese la tercera nota: ");
        n3 = sc.nextDouble();

        promedio = (n1 + n2 + n3) / 3;
        System.out.println("El promedio es: " + promedio);
    }
}
