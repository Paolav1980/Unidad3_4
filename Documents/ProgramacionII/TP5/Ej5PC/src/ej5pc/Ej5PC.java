/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej5pc;

/**
 *
 * @author Paola
 */
public class Ej5PC {

  
        
    public static void main(String[] args) {
        Propietario propietario = new Propietario("Luis Ramírez", "22334455");
        Computadora notebook = new Computadora("Lenovo", "254855l", "Yoga", "458");
        propietario.setComputadora(notebook);// vinculacion bidireccional 

        System.out.println("Propietario: " + notebook.getPropietario().getNombre());
        System.out.println("Placa Madre: " + notebook.getPlacamadre().getModelo());
        System.out.println("Chipset de Placa Madre: " + notebook.getPlacamadre().getChipset());

    }
    
}
