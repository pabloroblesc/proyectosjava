/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ProyectoParcialII;


public class Repuesto {
    
    //Atributos
    private String Codigo;
    private String Descripcion;
  /*  private String Marca;
    private String Linea;
    private String Modelo;*/
    private int Precio;
   /* private String Origen;
    private int Existencia;*/
    
    //Constructor

    public Repuesto(String Codigo, String Descripcion, String Marca, String Linea, String Modelo, int Precio, String Origen, int Existencia) {
        this.Codigo = Codigo;
        this.Descripcion = Descripcion;
   /*   this.Marca = Marca;
        this.Linea = Linea;
        this.Modelo = Modelo;*/
        this.Precio = Precio;
   /*   this.Origen = Origen;
        this.Existencia = Existencia;*/ 
    }
    
    //Setters

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

  /*  public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public void setLinea(String Linea) {
        this.Linea = Linea;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }*/

    public void setPrecio(int Precio) {
        this.Precio = Precio;
    }

  /*  public void setOrigen(String Origen) {
        this.Origen = Origen;
    }

    public void setExistencia(int Existencia) {
        this.Existencia = Existencia;
    }*/
    
    //Getters

    public String getCodigo() {
        return Codigo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

 /*   public String getMarca() {
        return Marca;
    }

    public String getLinea() {
        return Linea;
    }

    public String getModelo() {
        return Modelo;
    }*/

    public int getPrecio() {
        return Precio;
    }

  /*  public String getOrigen() {
        return Origen;
    }

    public int getExistencia() {
        return Existencia;
    }*/
    
    //Metodo ToString

    @Override
    public String toString() {
        return "Repuesto{" + "Codigo=" + Codigo + ", Descripcion=" + Descripcion + /*", Marca=" + Marca + ", Linea=" + Linea + ", Modelo=" + Modelo +*/ ", Precio=" + Precio + /*", Origen=" + Origen + ", Existencia=" + Existencia + */'}';
    }
    
    
    
}//Fin Clase Repuesto
