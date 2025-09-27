/*
 * Chimaltenango 01 de septiembre de 2025
 * Programador: Pablo Jose Robles
 * Descripcion: Tarea Arreglo de objetos
 */
package POO;

import java.util.Scanner;

//Declaracion de Atributos
public class Producto {
    //Atributos
    //se coloca el prefijo "a" haciendo refrencia a atributo
    String aCodigo; 
    String aNombre;
    float aPrecio;
    int aStock;
    
    //Declaracion de arreglo Producto
    Producto [] arregloProducto = new Producto[6];
    
    //Declaracion de Objeto Producto
    Producto objetoProducto;
    
    //Declaracion de constructor y parametros que recibira
    
    public Producto(String pCodigo,String pNombre,float pPrecio,int pStock)
    {
        aCodigo = pCodigo;
        aNombre = pNombre;
        aPrecio = pPrecio;
        aStock = pStock;
    }//Fin de Metodo constructor
    
    public Producto(){
        //Metodo constructor para sobrecarga de Metodos
        
    }
    
    //Metodo para ingreso de datos
    public void ingresarDatos(){
        //Creación de objeto "Teclado" que permitirá ingresar datos
        
        Scanner Teclado=new Scanner(System.in);
        
        //Declaracion de variables en memoria
        String vCodigo;
        String vNombre;
        float vPrecio;
        int vStock;
        
        System.out.println("========================================");
        System.out.println("Ingrese los datos del producto");
        System.out.println("========================================");
        System.out.println("");
        
        //Definicion del ciclo for para ingresar datos
        for(int i=0;i<6;i++){
            System.out.println("Codigo: ");
            vCodigo=Teclado.nextLine();
            System.out.println("Nombre: ");
            vNombre=Teclado.nextLine();
            System.out.println("Precio: ");
            vPrecio=Teclado.nextFloat();
            System.out.println("Stock: ");
            vStock=Teclado.nextInt();
            
            objetoProducto=new Producto(vCodigo,vNombre,vPrecio,vStock);
            
            arregloProducto[i]=objetoProducto;
            
            //Limpieza de buffer
            Teclado.nextLine();
            System.out.println("");
           
        }//Fin ciclo for
    }//Fin metodo ingresarDatos()
    
    public void mostrarInfo(){
        System.out.println("========================================");
        System.out.println("Informacion del producto");
        System.out.println("========================================");
        System.out.println("");
        
        for(int i=0;i<6;i++){
            System.out.println("Codigo: "+arregloProducto[i].aCodigo);
            System.out.println("Nombre: "+arregloProducto[i].aNombre);
            System.out.println("Precio: "+arregloProducto[i].aPrecio);
            System.out.println("Stock: "+arregloProducto[i].aStock);
            System.out.println("");
        }//Fin ciclo For
    }//Fin metodo mostrarInfo()
    
    public static void main(String[] args) {
        System.out.println("Tarea de arreglo de objetos");
        System.out.println("");
        //Creacion objetoInvocar para llamar metodos
        //ingresarDatos(), mostrarInfo()
        Producto objetoInvocar=new Producto();
        
        //Se invocael metodo ingresarDatos()
        objetoInvocar.ingresarDatos();
        
        //Se invoca el metodo mostrarInfo()
        objetoInvocar.mostrarInfo();
        
    }//Fin del metodo main()
}//Fin Clase Producto
