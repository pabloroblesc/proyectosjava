/*
 * Chimaltenango 20 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Proyecto 2do Parcial
 */
package ProyectoParcialII;

import java.io.*;
import java.util.*;

public class CRUDRepuesto {
    
    private static final String FILE_NAME = "repuestos.txt";
    
    //crear (agregar repuesto)
    public void crear (Repuesto repuesto) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(repuesto.toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }         
        
    }//fin crear
    
    //leer (Listar respuesto)
    
    public List<Repuesto> leer() {
        List<Repuesto> lista = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 3) {
                   lista.add(new Repuesto (datos[0], datos[1], Integer.parseInt(datos[2])));
                }
            }
    }catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }//Fin Actualizar 
    
    //Actualizar (Modificar Repuesto por Codigo)
    public void actualizar(String Codigo, Repuesto nuevoRepuesto) {
        List<Repuesto> lista = leer();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Repuesto r : lista) {
                if (r.getCodigo().equals (Codigo) ) {
                    bw.write(nuevoRepuesto.toString());
                } else {
                    bw.write(r.toString());
                }
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }//fin actualizar
    
    // Eliminar (repuesto por codigo)
    public void eliminar(String Codigo) {
        List<Repuesto> lista = leer();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Repuesto r : lista) {
                if (!r.getCodigo().equals(Codigo)) {
                    bw.write(r.toString());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    
    
     
    
}//Fin de clase CRUD Repuestos
