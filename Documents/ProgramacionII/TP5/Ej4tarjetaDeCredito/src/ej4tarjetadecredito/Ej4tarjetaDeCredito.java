/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej4tarjetadecredito;

/**
 *
 * @author Paola
 */
public class Ej4tarjetaDeCredito {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Cliente cliente = new Cliente("paola", "27854760"); 
       Banco banco = new Banco("Nacion", "23-27854760-4");
       TarjetaDeCredito visa = new TarjetaDeCredito("4550-7890-9850-4550", "19/05/25",banco);
       cliente.setTarjeta(visa);
       
       System.out.println("Cliente: "+ visa.getCliente().getNombre());
       System.out.println("Banco: "+ visa.getBanco().getNombre());
        
       
    }
    
}
