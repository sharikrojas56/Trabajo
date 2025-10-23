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
public class punto5 {
    
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de notas: ");
        int n = Sc.nextInt();

        int contador = 1;
        double nota, suma = 0;

        while (contador <= n) {
            System.out.print("Ingrese la nota " + contador + ": ");
            nota = Sc.nextDouble();
            suma = suma + nota;
            contador = contador + 1;
        }

        double promedio = suma / n;
        System.out.println("El promedio general es: " + promedio);

        Sc.close();
    }
}

