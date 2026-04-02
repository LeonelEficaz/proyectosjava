

package com.mycompany.arreglo2;

import java.util.Scanner;


public class Arreglo2 {

    public static void main(String[] args) {
       
        int i,d,c=0;
        int M[]=new int[5];
        Scanner teclado=new Scanner (System.in);
        for(i=0;i<5;i++) {
            System.out.print("Ingrese un numero");
            M[i]=teclado.nextInt();
                    
        }
        System.out.print("Ingrese un Divisor");
        d=teclado.nextInt();
        for(i=0;i<5;i++)  {
            
            if(M[i]%d ==0){
               c++;
              
                
                        
            
            }
                        
                   
               }        
       
       System.out.print("La cantidad de divisores es  :"+c);
       
                
}
}
        
        
        
    
  
          

                 
        
    

