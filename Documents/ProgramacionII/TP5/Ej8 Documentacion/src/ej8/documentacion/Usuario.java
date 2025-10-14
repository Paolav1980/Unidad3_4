/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej8.documentacion;

/**
 *
 * @author Paola
 */
public class Usuario {
    private String nombre;
    private String email;
    private FirmaDigital firmaDigital; //Agregacion 1:1

    public Usuario(String nombre, String email, FirmaDigital firmaDigital) {
        this.nombre = nombre;
        this.email = email;
        this.firmaDigital = firmaDigital; // Agregación: Usuario a  FirmaDigital
    }

    public FirmaDigital getFirmaDigital() {
        return firmaDigital;
    }

    public void setFirmaDigital(FirmaDigital firmaDigital) {
        this.firmaDigital = firmaDigital;
    }
    
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
}
