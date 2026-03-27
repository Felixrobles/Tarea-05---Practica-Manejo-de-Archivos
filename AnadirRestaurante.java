import java.io.*;
import java.util.Scanner;

public class AnadirRestaurante {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String archivoCSV = "Restaurants.csv";
        
        System.out.println("=== AÑADIR NUEVO RESTAURANTE ===\n");
        
        // Solicitar datos del nuevo restaurante
        System.out.print("Nombre del restaurante: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        
        System.out.print("Ciudad: ");
        String ciudad = scanner.nextLine();
        
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        
        System.out.print("Código Postal: ");
        String zipcode = scanner.nextLine();
        
        // Si la dirección contiene comas, envolver en comillas
        if (direccion.contains(",")) {
            direccion = "\"" + direccion + "\"";
        }
        
        // Crear la línea a añadir
        String nuevaLinea = String.format("%s,%s,%s,%s,%s", 
                                          nombre, direccion, ciudad, estado, zipcode);
        
        // Añadir al archivo
        try (FileWriter fw = new FileWriter(archivoCSV, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            pw.println(nuevaLinea);
            System.out.println("\n✓ Restaurante añadido correctamente!");
            
            // Mostrar el restaurante añadido
            System.out.println("\nDatos añadidos:");
            System.out.println(nuevaLinea);
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
        
        scanner.close();
    }
}