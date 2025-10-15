/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej10_cuentabancaria;

/**
 *
 * @author Paola
 */
public class Ej10_CuentaBancaria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Titular titular = new Titular("gauna Carlos ", "45570654");
        ClaveSeguridad clave = new ClaveSeguridad("2345556", "19/05/25");
        CuentaBancaria cuenta = new CuentaBancaria("112356667778", 244566.65, "Securitas", "19/05/23");
        titular.setCuenta(cuenta);
        System.out.println("Titular: " + cuenta.getTitular().getNombre());
        System.out.println("Saldo: " + cuenta.getSaldo());
        System.out.println("Clave: " + cuenta.getClaveseguridad().getCodigo());
        
    }
    
}
