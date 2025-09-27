
package POO;

import java.util.Scanner;

public class Personaa {
    //Atributos
        String DPI;
        String Nombre;
        int Edad;
        
    //Metodos
        public Personaa(String pDPI, String pNombre, int pEdad)
        {
            DPI = pDPI;
            Nombre = pNombre;
            Edad = pEdad;
            
        }//Fin Metodo Constructor
        
        public void mostrarInfo()
        {
            System.out.println("DPI:   "+DPI); 
            System.out.println("Nombre:  "+Nombre);
            System.out.println("Edad:  "+Edad);
        }//Fin Metodo MostrarInfo
        
        
        public static void main(String[] args) {
        
            Scanner Entrada = new Scanner(System.in);
            String vDPI, vNombre;
            int vEdad;
            System.out.println("Ingrese DPI: ");
            vDPI = Entrada.nextLine();
            System.out.println("Ingrese Nombre ");
            vNombre = Entrada.nextLine();
            System.out.println("Ingrese Edad: ");
            vEdad = Entrada.nextInt();
            
            Entrada.nextLine(); //Limpiar buffer
            
            Persona objpersona = new Persona (vDPI, vNombre, vEdad);
            objpersona.mostrarInfo();
            
            
    }
        
}
