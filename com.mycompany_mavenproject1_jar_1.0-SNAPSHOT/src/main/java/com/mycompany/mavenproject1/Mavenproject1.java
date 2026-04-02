/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author EliteBook
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        int i;
        int s=0;
       int n[]=new int [5];
        Scanner teclado = new Scanner (System.in);
        System.out.print("Ingrese el primer  numero");
        n[0]=teclado.nextInt();
        System.out.print("Ingrese el segundo numero");
        n[1]=teclado.nextInt();
        System.out.print("Ingrese el tercer numero");
        n[2]=teclado.nextInt();
        System.out.print("Ingrese el cuarto numero");
        n[3]=teclado.nextInt();
        System.out.print("Ingrese el quinto numero");
        n[4]=teclado.nextInt();
        for(i=0;i<=5;i++)
            s=s+n[i];
        System.out.println("La suma de los primeros 5 numeros es "+s);
                
        
        
        
        
        
               
                
   
   
    }
}
