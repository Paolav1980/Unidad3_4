/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej5pc;

/**
 *
 * @author Paola
 */
public class Propietario {
    private String dni;
    private String nombre;
    private Computadora computadora;

    public Propietario(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Computadora getComputadora() {
        return computadora;
    }

    public void setComputadora(Computadora computadora){
        this.computadora=computadora;
        if (computadora != null && computadora.getPropietario()!=this){
            computadora.setPropietario(this);
            }
    
    }   
}