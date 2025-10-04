/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author Paola
 */
public class Ej1_Pasaporte {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Foto f = new Foto("archivo/Paola.jpg", "jpg" );
       Pasaporte p = new Pasaporte("27854776", "19/05/1989", f );
       Titular t = new Titular ("Paola", "27854760");
       
       p.asignarTitular(t);
       
        System.out.println("Titular del pasaporte: " + p.getTitular().getNombre());
        System.out.println("Pasaporte del titular: " + t.getPasaporte().getNumero());
        System.out.println("Formato de la foto: " + p.getFoto().getFormato());
       
    }
    
}
