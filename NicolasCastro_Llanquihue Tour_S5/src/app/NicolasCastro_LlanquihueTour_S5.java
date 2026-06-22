/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;
import service.Gestionservicios;

/**
 * Clase principal del sistema Llanquihue Tour.
 * @author NICO
 */
public class NicolasCastro_LlanquihueTour_S5 { 

    public static void main(String[] args) {
    
       
        Gestionservicios gestor = new Gestionservicios();
        
        System.out.println("SISTEMA LLANQUIHUE TOUR");
       
        gestor.cargarDesdeArchivo("proveedores.txt");
        
        System.out.println("\nCatalogo General:");
        gestor.mostrarTodo();
        
        System.out.println("\nFILTRADO AUTOMATIZADO");
        gestor.buscarPorServicio("Gastronomia");
    }
    
}
