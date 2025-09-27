/*
 * Chimaltenango 13 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Ejemplo encapsulado de datos
 */
package Encapsulado;

//subclase Cliente
public class Cliente extends Persona {
    
    private String NIT;
    private String metodoPago;

    public void setNIT(String NIT) {
        this.NIT = NIT;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    //getters

    public String getNIT() {
        return NIT;
    }

    public String getMetodoPago() {
        return metodoPago;
    }
    
    
}//Fin clase clientes
