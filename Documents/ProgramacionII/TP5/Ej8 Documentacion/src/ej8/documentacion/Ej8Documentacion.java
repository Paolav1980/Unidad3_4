 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej8.documentacion;

/**
 *
 * @author Paola
 */
public class Ej8Documentacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         // Firma para el Usuario (AGREGACIÓN)
         
        FirmaDigital firma = new FirmaDigital("ARdddg676", "19/05/25");
        
        Usuario usu = new Usuario ("Alfonso", "holaque@tal", firma);
        
        
        // Documento crea SU PROPIA firma (COMPOSICIÓN)
        
        Documento doc = new Documento ("Solicitud de Alta", "Servicio B", "DOC123456", "19/05/25");
        
        System.out.println("Usuario:  " + usu.getNombre() + "Mail:" + usu.getEmail() );
        System.out.println("Hash de la firma Documento  " + doc.getFirmaDigital().getCodigoHash());
        System.out.println("Hash de la firma del Usuario: " + usu.getFirmaDigital().getCodigoHash());
    }
    
}
