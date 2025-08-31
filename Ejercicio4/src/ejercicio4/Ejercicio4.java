
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args){
        
        Scanner c = new Scanner(System.in);
        
        System.out.println("Digite un numero: ");
        int x = c.nextInt();
        
        System.out.println("Los 5 primeros multiplos de " + x);
        
        int i = 1;
                
        while(i<=5){
            
            System.out.println(x + " x " + i + " = " + x * i);
            i++;
          
        }
        
    }
    
}
