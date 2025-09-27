/*
 * Chimaltenango 13 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Ejemplo encapsulado de datos
 */
package Encapsulado;

public class Persona {
    
    private String DPI;
    private String Nombre;
    private int Edad;
    private String Profesion;
    private String Empresa;
    

    //Metodos set y get DPI

    public String getDPI() {
        return DPI;
    }

    public void setDPI(String DPI) {
        this.DPI = DPI;
    }//fin Metodos set y get DPI

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    public String getProfesion() {
        return Profesion;
    }

    public void setProfesion(String Profesion) {
        this.Profesion = Profesion;
    }

    public String getEmpresa() {
        return Empresa;
    }

    public void setEmpresa(String Empresa) {
        this.Empresa = Empresa;
    }

    
    }//fin metodo getDPI

    
}//fin clase persona
