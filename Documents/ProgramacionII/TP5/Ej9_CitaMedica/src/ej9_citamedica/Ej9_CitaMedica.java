/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej9_citamedica;

/**
 *
 * @author Paola
 */
public class Ej9_CitaMedica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Paciente enfermo = new Paciente("Carlos", "IOMA");
        Profesional doc = new Profesional("De Sanctis", "Cardiologo");
        CitaMedica cita = new CitaMedica("19/05/25", "13:50");
        
        cita.setProfesional(doc);
        cita.setPaciente(enfermo);
        
        System.out.println("Paciente: " + cita.getPaciente().getNombre());
        System.out.println("Profesional: " + cita.getProfesional().getNombre());
        
        
    }
    
}
