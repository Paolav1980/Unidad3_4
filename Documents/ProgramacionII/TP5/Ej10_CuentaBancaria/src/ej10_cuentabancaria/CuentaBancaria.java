/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej10_cuentabancaria;

/**
 *
 * @author Paola
 */
public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad claveseguridad;
    private Titular titular;

    public CuentaBancaria(String cbu, double saldo, String codigo, String ultmimaModificacion) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.claveseguridad = new ClaveSeguridad(codigo, ultmimaModificacion);
    }

    public String getCbu() {
        return cbu;
    }

    public void setCbu(String cbu) {
        this.cbu = cbu;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public ClaveSeguridad getClaveseguridad() {
        return claveseguridad;
    }
    
    public void setTitular(Titular titular) {
        this.titular = titular;
        
        
        
        
        if (titular != null && titular.getCuenta() != this) {
        titular.setCuenta(this);
        }
    }

    public Titular getTitular() {
        return titular;
    }
    
    

}
