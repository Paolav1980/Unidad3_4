/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej6reserva;

/**
 *
 * @author Paola
 */
public class Ej6Reserva {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Cliente a = new Cliente("Paola", "2222545663");
       Mesa bahia = new Mesa (2,4);
       Reserva fiesta = new Reserva("19/05/25", "20:30",bahia);
       fiesta.setCliente(a);
        System.out.println("Cliente: " + fiesta.getCliente().getNombre());
        System.out.println("Mesa : " + fiesta.getMesa().getNumero());
       
               
    }
    
}
