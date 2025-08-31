
package ejercicio2;

import java.util.Scanner;


public class Ejercicio2 {

    public static void main(String[] args) {

        
        Scanner lec = new Scanner(System.in);
       
        System.out.println("DIAS DE LA SEMANA");
        String dias = "1. Lunes" + "\n" + "2. Martes" + "\n" + "3. Miercoles" + "\n"
        + "4. Jueves" + "\n" + "5. Viernes " + "\n" + "6. Sabado" + "\n" + "7. Domingo" + "\n";
        
        System.out.println(dias);
        
        System.out.println("Digite dia de la semana: ");
        
        int opc = lec.nextInt();
        
        lec.close();
       
        switch(opc){
            
            case 1: System.out.println("Es un dia laboral");
            break;
            
            case 2: System.out.println("Es un dia laboral");
            break;
            
            case 3: System.out.println("Es un dia laboral");
            break;
            
            case 4: System.out.println("Es un dia laboral");
            break;
            
            case 5: System.out.println("Es un dia laboral");
            break;
            
            case 6: System.out.println("Es un fin de semana");
            break;
            
            case 7: System.out.println("Es un fin de semana");
            break;
            
            default: System.out.println("Opcion no valida");
            break;
       
        } 
    }
    
}
