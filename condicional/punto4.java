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
public class punto4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, n2, n3;

        System.out.print("Ingrese el primer número: ");
        n1 = sc.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        n2 = sc.nextDouble();
        System.out.print("Ingrese el tercer número: ");
        n3 = sc.nextDouble();

        if (n1 > n2 && n1 > n3)
            System.out.println("El número mayor es: " + n1);
        else if (n2 > n3)
            System.out.println("El número mayor es: " + n2);
        else
            System.out.println("El número mayor es: " + n3);
    }
}

