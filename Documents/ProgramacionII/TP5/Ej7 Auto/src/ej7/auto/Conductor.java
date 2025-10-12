/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej7.auto;

/**
 *
 * @author Paola
 */
public class Conductor {
   private String Nombre;
   private String Licencia;
   private Vehiculo vehiculo;

    public Conductor(String Nombre, String Licencia) {
        this.Nombre = Nombre;
        this.Licencia = Licencia;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getLicencia() {
        return Licencia;
    }

    public void setLicencia(String Licencia) {
        this.Licencia = Licencia;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        if (vehiculo != null && vehiculo.getConductor()!= this){
          vehiculo.setConductor(this);  
        }
    }
   
   
}
