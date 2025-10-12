/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej7.auto;

/**
 *
 * @author Paola
 */
public class Motor {
    private String tipo;
    private String nuemeroSerie;

    public Motor(String tipo, String nuemeroSerie) {
        this.tipo = tipo;
        this.nuemeroSerie = nuemeroSerie;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNuemeroSerie() {
        return nuemeroSerie;
    }

    public void setNuemeroSerie(String nuemeroSerie) {
        this.nuemeroSerie = nuemeroSerie;
    }
    
    
    
}
