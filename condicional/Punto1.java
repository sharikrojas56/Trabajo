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
public class Punto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.print("Ingrese un número: ");
        numero = sc.nextInt();

        if (numero % 2 == 0)
            System.out.println("El número es par");
        else
            System.out.println("El número es impar");
    }
}


