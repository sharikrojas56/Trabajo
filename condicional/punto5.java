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
public class punto5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota;

        System.out.print("Ingrese la nota final: ");
        nota = sc.nextDouble();

        if (nota >= 4.5)
            System.out.println("Excelente");
        else if (nota >= 3.0)
            System.out.println("Bueno");
        else
            System.out.println("Insuficiente");
    }
}
