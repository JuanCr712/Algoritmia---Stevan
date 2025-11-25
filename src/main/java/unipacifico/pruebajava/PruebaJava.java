/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package unipacifico.pruebajava;

/**
 *
 * @author ALUMNO#
 */
import java.util.Scanner;

public class PruebaJava {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
       
        System.out.println("-------------");
        System.out.println("Hello World!");
        System.out.println("-------------");
        
        int Num1, Num2, Resultado; 
       
        
        
        System.out.println("Ingresa el primer Numero");
          Num1 = in.nextInt();
          
          System.out.println("Ingresa el Segundo Numero");
          Num2 = in.nextInt();
          
          Resultado = Num1 + Num2;
          
          System.out.println("El Resultado de la suma es " + Resultado);
          
    }
}
