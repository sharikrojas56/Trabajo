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
public class Punto2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radio, area, perimetro;

        System.out.print("Ingrese el radio del círculo: ");
        radio = sc.nextDouble();

        area = Math.PI * Math.pow(radio, 2);
        perimetro = 2 * Math.PI * radio;

        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
    }
}
