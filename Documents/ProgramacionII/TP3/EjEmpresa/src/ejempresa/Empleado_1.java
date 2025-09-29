package ejempresa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Paola
 */
public class Empleado_1 {
    private static int contador = 0;
    private final int id;
    private String nombre;

    public int getId() {
        return id;
    }
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0;


//Constructor 
    public Empleado_1(int id, String nombre, String puesto, double salario) {
       
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        this.id = id;
        Empleado_1.totalEmpleados++;
        
    }
    
    
 //   Constructor sobrecargado nombre, puesto id automático y salario por defecto     
//getters y setters 
    
public Empleado_1(String nombre, String puesto) {
       
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 120000;
        this.id = ++Empleado_1.contador;
        Empleado_1.totalEmpleados++;
    }




    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public static int gettotalEmpleados() {
        return totalEmpleados;
    }

    public static void settotalEmpleados(int TotalEmpleados) {
        Empleado_1.totalEmpleados = TotalEmpleados;
    }
        
// Metodo Actualizar Salario
    
    public void actualizarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100.0);
    }
    
// Metodo Actualizar saldo por monto fijo
    public void actualizarSalario(int montoFijo) {
        this.salario += montoFijo;
    }    

 // Metodo to String 

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "Empleado [ id=" + id + ",  nombre=" + nombre + ", puesto=" + puesto + ", salario=" + salario + "]";
    }    
    
    public static int mostrartotalEmpleados() {
    return gettotalEmpleados();
}
    
}

