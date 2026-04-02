/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ejemploherencia;

/**
 *
 * @author ASUS VIVOBOOK
 */
public class Ejemploherencia {

    public static void main(String[] args) {
        //Objeto de la clase Gato
        Gato miGatito = new Gato();
        miGatito.nombre = "Garfield";
        miGatito.color = "Naranja";
        miGatito.raza = "Garfio";
        
        miGatito.maullar();//Metodo no heredado 
        miGatito.comer();//Metodo heredado 
        miGatito.dormir();//Metodo heredado
    }
}
