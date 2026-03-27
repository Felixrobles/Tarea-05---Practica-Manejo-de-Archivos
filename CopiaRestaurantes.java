import java.io.*;

public class CopiaRestaurantes {
    public static void main(String[] args) {
        String archivoOrigen = "Restaurants.csv";
        String archivoDestino = "Restaurants2.csv";
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivoOrigen));
             PrintWriter pw = new PrintWriter(new FileWriter(archivoDestino))) {
            
            String linea;
            boolean primeraLinea = true;
            int contadorExcluidos = 0;
            int contadorCopiados = 0;
            
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    // Copiar encabezado
                    pw.println(linea);
                    primeraLinea = false;
                    continue;
                }
                
                // Dividir la línea por comas, considerando comillas
                String[] datos = linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                
                if (datos.length >= 5) {
                    String zipcode = datos[4].trim().replace("\"", "");
                    
                    // Si el código postal NO empieza con 6, copiar
                    if (!zipcode.startsWith("6")) {
                        pw.println(linea);
                        contadorCopiados++;
                    } else {
                        contadorExcluidos++;
                        System.out.println("Excluido: " + datos[0] + " (CP: " + zipcode + ")");
                    }
                }
            }
            
            System.out.println("\n=== RESUMEN ===");
            System.out.println("✓ Archivo copiado a: " + archivoDestino);
            System.out.println("✓ Restaurantes copiados: " + contadorCopiados);
            System.out.println("✓ Restaurantes excluidos (CP que empieza por 6): " + contadorExcluidos);
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo " + archivoOrigen);
        } catch (IOException e) {
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
}