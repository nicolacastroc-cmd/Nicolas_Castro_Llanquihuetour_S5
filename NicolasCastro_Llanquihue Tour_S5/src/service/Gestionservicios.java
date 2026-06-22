/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author NICO
 */
import model.Proveedores;
import java.io.File;
import java.io.FileNotFoundException; // Importación específica para el archivo
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase para la gestión de servicios de proveedores.
 * @author NICO
 */
public class Gestionservicios {
    // Uso de la interfaz List como buena práctica de diseño
    private java.util.List<Proveedores> listaProveedores = new ArrayList<>(); 

    public void cargarDesdeArchivo(String ruta) {
        File archivo = new File(ruta);
        
       
        try (Scanner lector = new Scanner(archivo)) { 
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim(); // .trim() elimina espacios en blanco 
                
                if (linea.isEmpty()) {
                    continue;
                }
                
                String[] datos = linea.split(";");
                if (datos.length == 3) {
                    
                    listaProveedores.add(new Proveedores(datos[0].trim(), datos[1].trim(), datos[2].trim()));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo no fue encontrado en la ruta: " + ruta);
        } catch (Exception e) {
            System.out.println("Error de carga: " + e.getMessage());
        }
    }

    public void mostrarTodo() {
        if (listaProveedores.isEmpty()) {
            System.out.println("No hay proveedores registrados.");
            return;
        }
        for (Proveedores p : listaProveedores) {
            System.out.println(p);
        }
    }

    public void buscarPorServicio(String tipo) {
        System.out.println("Resultados para: " + tipo);
       
        
        long coincidencia = listaProveedores.stream()
            .filter(p -> p.getServicio().equalsIgnoreCase(tipo.trim()))
            .peek(System.out::println) // Imprime de forma eficiente durante el flujo
            .count();
            
        if (coincidencia == 0) {
            System.out.println("No se encontraron proveedores para el servicio: " + tipo);
        }
    }
}

    

