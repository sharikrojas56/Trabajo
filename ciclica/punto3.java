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
public class punto3 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int numero = Sc.nextInt();

        int contador = 1;

        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador = contador + 1;
        }

        Sc.close();
    }
}

