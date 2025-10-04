

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Paola
 */



public class Titular {
   private String nombre;
   private String dni;
   private Pasaporte pasaporte;//relacion bidireccional 1 a 1 

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
       
    }

    
    
    public  Pasaporte getPasaporte() {
        return pasaporte;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }
   
   public void asignarPasaporte(Pasaporte nuevoPasaporte){
       this.pasaporte = nuevoPasaporte;
       
        // Evita null y recursión infinita; completa el vínculo del otro lado
        
       if (nuevoPasaporte != null && nuevoPasaporte.getTitular() != this ){
           nuevoPasaporte.asignarTitular(this);
       }
   }
}

