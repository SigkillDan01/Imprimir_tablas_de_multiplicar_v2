/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package imprimir_tablas_de_multiplicar_4;

import java.util.Scanner;

/**
 *
 * @author SigkillDan01
 */
public class Imprimir_tablas_de_multiplicar_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int numero_inicial;
        int numero_final;
        int aux = 1;
        int[][] arreglo;
        Scanner scn = new Scanner(System.in);
        System.out.print("➤➤ INGRESE EL RANGO INICIAL: ");
        numero_inicial = scn.nextInt();
        System.out.print("➤➤ INGRESE EL RANGO FINAL: ");
        numero_final = scn.nextInt();
        int filas = 1 + (numero_final - numero_inicial);
        int columna = 10;
        int numero = numero_inicial;
        int contador = 1;
        arreglo = new int[filas][columna];
        System.out.println(" ");
        for (int j = 0; j < filas; j++) {
            for (int i = 0; i < columna; i++) {
                arreglo[j][i] = numero_inicial * aux++;
            }
            aux = 1;
            numero_inicial++;
        }
        for (int j = 0; j < filas; j++) {
            for (int i = 0; i < columna; i++) {
                System.out.print("\t [" + numero + " X " + contador+++ " = " + arreglo[j][i] + "] ");    
            }
            numero++;
            contador=1;
            System.out.println(" ");
        }
        System.out.println(" ");  
    }
}
