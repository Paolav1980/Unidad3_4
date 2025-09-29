/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejempresa;

/**
 *
 * @author Paola
 */
public class EjEmpresa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Empleado_1 a = new Empleado_1(100, "Paola", "Vendedora", 100.0);
       Empleado_1 b = new Empleado_1("Carla", "Docente");
       
       
        System.out.println("a");
        System.out.println("b");
        System.out.println("Total empleados: " + Empleado_1.mostrartotalEmpleados());
        
        a.actualizarSalario(100);
        b.actualizarSalario(20);
        
        System.out.println(a);
        System.out.println(b);
        
                
    }
    
}
