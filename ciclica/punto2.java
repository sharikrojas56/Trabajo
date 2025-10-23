/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciclica;
    import java.util.Scanner;

/**
 *
 * @author user
 */
public class punto2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero N: ");
        int n = sc.nextInt();

        int num = 1;
        int suma = 0;

        while (num <= n) {
            suma = suma + num;
            num = num + 1;
        }

        System.out.println("La suma de los primeros " + n + " numeros es: " + suma);
        sc.close();
    }
}

