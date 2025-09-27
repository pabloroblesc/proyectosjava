/*
 * Chimaltenango 06 de septiembre de 2025
 * Programador: Pablo Robles
 * Ejemplo de herencia, subclase estudiante hereda de super clase persona
 */
package Herencia;
public class Principal {
    public static void main(String[] args) {
        //Crear un objeto Estudiante
        System.out.println("------------Datos de empleado------------");
        Empleado objEmpleado= new Empleado ("01","HP","Computo","Promotor",123,"3013798660101","Pablo Robles",26,);
                objEmpleado.mostrarDatos();
    }//
}//Fin clase Principal
