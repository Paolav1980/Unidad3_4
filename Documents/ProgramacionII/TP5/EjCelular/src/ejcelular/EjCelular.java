/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejcelular;

/**
 *
 * @author Paola
 */
public class EjCelular {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario p = new Usuario("Paola","27854760");
        Bateria b = new Bateria("7000arg", 7000);
        Celular c = new Celular(1111222233,"motorola","OneFusion",b);
        p.setCelular(c);
        System.out.println("El Usuario: " + c.getUsuario().getNombre());
        System.out.println("Necesita la Batería: " + c.getBateria().getModelo());
    }
    
}
