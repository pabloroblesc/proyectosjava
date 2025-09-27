/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Encapsulado;


public class Principal {
    public static void main(String[] args) {
        Persona objPersona1 = new Persona();
        
        //Ingresar datos
        objPersona1.setDPI("3013798660101");
        objPersona1.setNombre("Pablo Robles");
        objPersona1.setEdad(26);
        objPersona1.setProfesion("Promotor");
        objPersona1.setEmpresa("HP");


        
        //Mostrar datos con getters()
        System.out.println("DPI: "+objPersona1.getDPI());
        System.out.println("Nombre "+objPersona1.getNombre());
        System.out.println("Edad: "+objPersona1.getEdad());
        System.out.println("Profesion: "+objPersona1.getProfesion());
        System.out.println("Empresa: "+objPersona1.getEmpresa());
        
        
        //Datos del cliente
        Cliente objCliente = new Cliente();
        objCliente.setNIT("236489-9");
        objCliente.setMetodoPago("Tarjeta de credito");
        
        //MOSTRAR DATOS DE CLIENTE
        
        System.out.println("NIT: "+objCliente.getNIT());
        System.out.println("Metodo de Pago: "+objCliente.getMetodoPago());
        
    }//Fin metodo main
}// Fin clase principal
