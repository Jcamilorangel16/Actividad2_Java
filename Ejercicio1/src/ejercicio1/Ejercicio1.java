
package ejercicio1;

import java.util.Scanner;


public class Ejercicio1 {

    public static void main(String[] args){
        
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Digite nombre del usuario ");
       String nombre = sc.nextLine();
       
       System.out.println("Ahora ingresa su edad: ");
       int edadUsuario = sc.nextInt();
       
       System.out.println("Digite salario base del usuario: ");
       int sal_base = sc.nextInt();
       
       int sal_anual = sal_base * 12;
       int doble_edad = edadUsuario * 2;
       
       sc.close();
       
       
       String resultado = "Nombre: " + nombre + "\n" + "Salario anual: " 
               + sal_anual + "\n" + "Doble de su edad: " + doble_edad;
 
       System.out.println(resultado);
    }
    
}
