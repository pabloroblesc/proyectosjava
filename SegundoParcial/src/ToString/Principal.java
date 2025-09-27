/*
 * Chimaltenango 20 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Ejemplo de uso de ToString
 */
package ToString;

public class Principal {
   
    public static void main(String[] args) {
        
        Persona objPersona = new Persona("3013 79866 0101","Pablo Jose Robles","Masculino", 26, 1.70);
        
        System.out.println(objPersona);
        System.out.println(" ");
         Persona objPersona2 = new Persona("5489 71236 0101","Sofia Aleman", "Femenino", 24, 1.60);
         System.out.println(objPersona2);
         System.out.println(" ");
         Persona objPersona3 = new Persona("5852 77416 0101","Paula Garcia", "Femenino", 18, 1.50);
         System.out.println(objPersona3);
        
    }//Fin metodo Main
    
}//Fin de clase Principal
