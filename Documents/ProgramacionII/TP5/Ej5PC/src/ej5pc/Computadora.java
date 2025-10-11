/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej5pc;

/**
 *
 * @author Paola
 */
public class Computadora {
   private String marca;
   private String numeroSerie;
   private PlacaMadre placamadre;//Composicion 1 1 
   private Propietario propietario;

    public Computadora(String marca, String numeroSerie, String modelo, String chipset) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placamadre = new PlacaMadre(modelo, chipset); // se crea internamente 
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public PlacaMadre getPlacamadre() {
        return placamadre;
    }

   
       
    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario){
        this.propietario=propietario;
        if (propietario != null && propietario.getComputadora()!=this){
            propietario.setComputadora(this);
            }
    }
    
}
   
   

