/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana14.pkg1;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class SEMANA141 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner teclado = new Scanner (System.in) ;
        
        double calificacion1,calificacion2,calificacion3,promedio;
        
        String alumno ;
        
        System.out.println("ingrese el nombre del alumno: ");
        alumno= teclado.nextLine ();
         System.out.println("ingrese la calificacion 1:");
        calificacion1=teclado.nextDouble();
         System.out.println("ingrese la calificacion 2:");
        calificacion2=teclado.nextDouble();
         System.out.println("ingrese la calificacion 3:");
        calificacion3=teclado.nextDouble();
        
        promedio= (calificacion1 + calificacion2+ calificacion3)/3;
        System.out.println("El promedio final del alumno:"+alumno+"\n es de:"+promedio);
        
    }
    
}

