/*
 * Chimaltenango 06 de septiembre de 2025
 * Programador: Pablo Robles
 * Ejemplo de herencia, subclase empleado hereda de super clase persona
 */
package Herencia;

public class Empleado extends Persona {
    
    String CodEmpleado;
    String Empresa;
    String Departamento;
    String Puesto;
    double Salario;
    
    //Metodos

    public Empleado(String CodEmpleado, String Empresa, String Departamento, String Puesto, double Salario, String DPI, String Nombre, int Edad) {
        super(DPI, Nombre, Edad);
        this.CodEmpleado = CodEmpleado;
        this.Empresa = Empresa;
        this.Departamento = Departamento;
        this.Puesto = Puesto;
        this.Salario = Salario;
    }//fin constructor
    
   
    @Override
    public void mostrarDatos() {
        
        System.out.println("Codigo: "+CodEmpleado);
        System.out.println("Empresa: "+Empresa);
        System.out.println("Departamento: "+Departamento);
        System.out.println("Puesto: "+Puesto);
        System.out.println("Salario: "+Salario);
    }
    
    
    
    
}
