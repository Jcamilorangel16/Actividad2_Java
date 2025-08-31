
package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

   public static void main(String[] args){
        
       Scanner sc = new Scanner(System.in);
       
       int estudiantes = 3;
       int asignaturas = 3;
        
        double[][] nota = new double[estudiantes][asignaturas];
        
        for(int i=0;i<estudiantes;i++){
            
            System.out.println("\nEstudiante " + (i + 1) + "\n" );
            
            for(int j=0;j<asignaturas;j++){
                
                System.out.print("Digite su nota de la asignatura " + (j+1) + ": ");
                nota[i][j] = sc.nextDouble();
            }
        }
        
        System.out.println("\nPromedio por estudiante");
        
        for(int i=0;i<estudiantes;i++){
            
            double suma = 0;
                    
            for(int j=0;j<asignaturas;j++){
                
                suma += nota[i][j];
            }
            double promedio = suma / asignaturas;
            
            System.out.println("Estudiante " + (i+1) + ": " + promedio);         
        }
        
        System.out.println("\nPromedio por asignatura");
        
        for(int j=0;j<asignaturas;j++){
            
            double suma = 0;
                    
            for(int i=0;i<estudiantes;i++){
                
                suma+= nota[i][j];
            }
            double promedio = suma / estudiantes;
            
            System.out.println("Asignatura " + (j+1) + ": " + promedio);         
        }
         
       sc.close();
            
    }
    
}
