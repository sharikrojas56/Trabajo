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
public class Punto3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius, fahrenheit;

        System.out.print("Ingrese grados Celsius: ");
        celsius = sc.nextDouble();

        fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Equivalente en Fahrenheit: " + fahrenheit);
    }
}
