/*
    Chimaltenango 23 de agosto 2025
    Programador: Pablo Robles
    Descripcion: Ejemplo Clases y Objetos
 */
package POO;
public class Persona {
    //Atributos
        String DPI;
        String Nombre;
        int Edad;
        
    //Metodos
        public Persona(String pDPI, String pNombre, int pEdad)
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
            System.out.println("Ejemplo POO, Clases y Metodos");
            //Crear tres objetos de persona, reservar memoria para los objetos
            
            Persona persona1;
            Persona persona2;
            Persona persona3;
                    
            
            //Incializar objeto persona1 con valores asignados
            Persona persona1 = new Persona ("3013 79866 0101","Pablo Robles",26)
            Persona persona2 = new Persona ("3119 29995 0701","Esdras Chocaju",25)
            Persona persona3 = new Persona ("2985 36196 0407","Otto Linares",20)       
            //Llamar metodo MostrarInfo()
                    persona1.mostrarInfo();
    }//Fin metodo Main
}//Fin Clase Persona
