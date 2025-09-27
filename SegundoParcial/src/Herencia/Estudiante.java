/*
 * Chimaltenango 06 de septiembre de 2025
 * Programador: Pablo Robles
 * Ejemplo de herencia, subclase estudiante hereda de super clase persona
 */
package Herencia;

public class Estudiante extends Persona{
    //Atributos
    String Carrera;
    String Grado;
    //Metodos

    public Estudiante(String Carrera, String Grado, String DPI, String Nombre, int Edad) {
        super(DPI, Nombre, Edad);
        this.Carrera = Carrera;
        this.Grado = Grado;
    }//Fin Metodo Estudiante

    @Override
    public void mostrarDatos() {
        super.mostrarDatos(); //Solo incluye los atributos de super clase, se debe agregar el resto de atributos 
        System.out.println("Carrera: "+Carrera);
        System.out.println("Grado: "+Grado);
    }//Fin Metodo mostrarDatos()  de estudiante

}//Fin subclase estudiante
