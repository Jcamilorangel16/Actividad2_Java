
package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args){
        
        Scanner pl = new Scanner(System.in);
        
        System.out.println("Digite la base del rectangulo");
        int base = pl.nextInt();
        
        System.out.println("Digite la altura del rectangulo");
        int altura = pl.nextInt();
   
        double Base = base;
        double Altura = altura;
        
        double Area = calcular_area_rectangulo(Base,Altura);
        
        System.out.print("El area del rectangulo es: " + Area + "\n");
        
    }
    
    public static double calcular_area_rectangulo(double Base,double Altura){
    
        return Base * Altura;
        
    }
    
}
