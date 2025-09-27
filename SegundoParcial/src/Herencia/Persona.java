/*
 * Chimaltenango 06 de septiembre de 2025
 * Programador: Pablo Robles
 * Ejemplo de herencia
 */
package Herencia;
public class Persona {//Super clase
    //Atributos
    String DPI;
    String Nombre;
    int Edad;
    
    //Metodos

    public Persona(String DPI, String Nombre, int Edad) {
        this.DPI = DPI;
        this.Nombre = Nombre;
        this.Edad = Edad;
    }//Fin Metodo constructor
    
    public void mostrarDatos(){
        System.out.println("DPI: "+DPI);
        System.out.println("Nombre "+Nombre);
        System.out.println("Edad: "+Edad);
    }//Fin Metodo mostrarDatos()
    
    
}//Fin Clase Persona
