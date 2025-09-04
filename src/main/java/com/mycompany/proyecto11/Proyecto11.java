/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto11;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class Proyecto11 {

    public static void main(String[] args) {
        int[][] matriz = {{2,15,17}, {4,15,20}, {10,12,19}};
        imprimir(matriz);
            
        int[][]matriz2 = {{6,8,12}, {13,25,16}, {4,7,10}};
        imprimir(matriz2);
            
    }
    static void imprimir(int [][] a){
        for (int[]fila : a) 
            System.out.println(Arrays.toString(fila));
   }
          
    }

