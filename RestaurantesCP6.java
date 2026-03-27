import java.io.*;

public class RestaurantesCP6 {
    public static void main(String[] args) {
        String archivoCSV = "Restaurants.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivoCSV))) {
            String linea;
            boolean primeraLinea = true;
            
            System.out.println("=== RESTAURANTES CON CÓDIGO POSTAL QUE EMPIEZA POR 6 ===\n");
            
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    // Mostrar encabezado
                    System.out.println(linea);
                    System.out.println("-".repeat(80));
                    primeraLinea = false;
                    continue;
                }
                
                // Dividir la línea por comas, pero considerando comillas
                String[] datos = linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                
                if (datos.length >= 5) {
                    String zipcode = datos[4].trim().replace("\"", "");
                    
                    // Verificar si el código postal empieza con 6
                    if (zipcode.startsWith("6")) {
                        System.out.println(linea);
                    }
                }
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo " + archivoCSV);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}