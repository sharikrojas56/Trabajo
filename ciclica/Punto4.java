/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ciclica;

/**
 *
 * @author user
 */
public class Punto4 {
    public static void main(String[] args) {
        int num = 1;
        int pares = 0;

        while (num <= 50) {
            if (num % 2 == 0) {
                pares = pares + 1;
            }
            num = num + 1;
        }

        System.out.println("Hay " + pares + " numeros pares entre 1 y 50.");
    }
}

