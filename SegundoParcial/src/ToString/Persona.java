/*
 * Chimaltenango 20 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Ejemplo de uso de ToString
 */
package ToString;

public class Persona {
    
    //Atributos
    String DPI;
    String Nombre;
    String Genero;
    int Edad;
    double Estatura;
    
    
    //Metodo constructor

    public Persona(String DPI, String Nombre, String Genero, int Edad, double Estatura) {
        this.DPI = DPI;
        this.Nombre = Nombre;
        this.Genero = Genero;
        this.Edad = Edad;
        this.Estatura = Estatura;
    }

    
    
    //Metodo ToString, parecido al metodo Mostrar dato

    @Override
    public String toString() {
        return "Persona{" + "DPI=" + DPI + ", Nombre=" + Nombre + ", Genero=" + Genero + ", Edad=" + Edad + ", Estatura=" + Estatura + '}';
    }

    
    
}//Fin clase Persona
