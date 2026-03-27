import java.io.File;
import java.util.Scanner;

public class InfoFichero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Introduce la ruta del fichero o directorio: ");
        String ruta = scanner.nextLine();
        
        File archivo = new File(ruta);
        
        // Verificar si existe
        if (archivo.exists()) {
            System.out.println("✓ El fichero/directorio existe");
            
            // Verificar si es directorio o fichero
            if (archivo.isDirectory()) {
                System.out.println("✓ Es un DIRECTORIO");
                System.out.println("Contenido del directorio:");
                String[] contenido = archivo.list();
                if (contenido != null) {
                    for (String item : contenido) {
                        System.out.println("  - " + item);
                    }
                }
            } else if (archivo.isFile()) {
                System.out.println("✓ Es un FICHERO");
                System.out.println("  - Nombre: " + archivo.getName());
                System.out.println("  - Tamaño: " + archivo.length() + " bytes");
                System.out.println("  - Se puede leer: " + (archivo.canRead() ? "Sí" : "No"));
                System.out.println("  - Se puede escribir: " + (archivo.canWrite() ? "Sí" : "No"));
                System.out.println("  - Ruta absoluta: " + archivo.getAbsolutePath());
            }
        } else {
            System.out.println("✗ El fichero/directorio NO existe");
        }
        
        scanner.close();
    }
}