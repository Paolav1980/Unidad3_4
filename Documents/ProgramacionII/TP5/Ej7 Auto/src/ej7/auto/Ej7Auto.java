/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej7.auto;

/**
 *
 * @author Paola
 */
public class Ej7Auto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Conductor a = new Conductor("Paola", "4525853335A");
       Motor Ford = new Motor("Sprint", "4541222ff57a");
       Vehiculo Alfa =new Vehiculo ("A225FD", "Beta",Ford);
       a.setVehiculo(Alfa);
       
        System.out.println("Conductor:  " + Alfa.getConductor().getNombre());
        System.out.println("Motor:  "+ Alfa.getMotor().getTipo());
        
        
    }
    
}
