/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ProyectoParcialII;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        CRUDRepuesto crud = new CRUDRepuesto();
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("===== CRUD Repuesto =====");
            System.out.println("1. Crear");
            System.out.println("2. Leer");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese Codigo: ");
                    String Codigo = sc.nextLine();
                    System.out.print("Ingrese Descripcion: ");
                    String Descripcion = sc.nextLine();
                    System.out.print("Ingrese Precio: ");
                    int Precio = sc.nextInt();
                    crud.crear(new Repuesto(Codigo, Descripcion, Precio));
                    break;
                    
                case 2:
                    List<Repuesto> lista = crud.leer();
                    System.out.println("--- Lista de Repuestos ---");
                    for (Repuesto r : lista) {
                        System.out.println(r.getCodigo() + " - " + r.getCodigo() + " - " + r.getPrecio());
                    }
                    break;

                case 3:
                    System.out.print("Ingrese Codigo de repuesto a actualizar: ");
                    String CodigoAct = sc.nextLine();
                    System.out.print("Nueva descripcion: ");
                    String nuevaDescripcion = sc.nextLine();
                    System.out.print("Nuevo precio: ");
                    int nuevoPrecio = sc.nextInt();
                    crud.actualizar(CodigoAct, new Repuesto(CodigoAct, nuevaDescripcion, nuevoPrecio));
                    break;

                case 4:
                    System.out.print("Ingrese Codigo de repuesto a eliminar: ");
                    String CodigoDel = sc.nextLine();
                    crud.eliminar(CodigoDel);
                    break;    
            }//fin metodo switch
        }/*fin metodo do*/ while (opcion != 5);
        
        sc.close(); 
    }//fin metodo main
    
}//fin clase main
