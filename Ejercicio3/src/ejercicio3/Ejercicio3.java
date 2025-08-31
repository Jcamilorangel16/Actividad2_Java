
package ejercicio3;

import java.util.Scanner;


public class Ejercicio3 {

    public static void main(String[] args){
        
        Scanner sec = new Scanner(System.in);
        
        System.out.println("Digite un numero");
        
        int n = sec.nextInt();
        
        System.out.println("los divisores de " + n + " son: ");
        
        for(int i=1;i<=n;i++){
            
            if(n % i == 0){
                
                System.out.println(i);
            }
        }
        sec.close();
    } 
}
