/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Paola
 */



public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto;//Relacion // pertenece a pasaporte 
    private Titular titular;// relacion 1 a 1 bidireccional
    

    public Pasaporte(String numero, String fechaEmision,Foto foto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = foto;
        
    }

    public String getNumero() {
        return numero;
    }

    public String getfechaEmision() {
        return fechaEmision;
    }

    public Foto getFoto() {
        return foto;
    }

    public Titular getTitular() {
        return titular;
    }
    //si no tiene pasaporte, asigno uno 
    public void asignarTitular(Titular nuevoTitular){
        this.titular = nuevoTitular;
        
        if (nuevoTitular != null && nuevoTitular.getPasaporte()!= this){
            nuevoTitular.asignarPasaporte(this);
        }
        
    }
}
