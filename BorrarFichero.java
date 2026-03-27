import java.io.File;
import java.util.Scanner;

public class BorrarFichero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== ELIMINAR FICHERO ===\n");
        System.out.print("Introduce la ruta del fichero a eliminar: ");
        String ruta = scanner.nextLine();
        
        File archivo = new File(ruta);
        
        // Verificar si existe
        if (!archivo.exists()) {
            System.out.println("✗ El fichero no existe");
        } else if (archivo.isDirectory()) {
            System.out.println("✗ La ruta especificada es un directorio, no un fichero");
            System.out.print("¿Deseas eliminar el directorio y todo su contenido? (s/n): ");
            String respuesta = scanner.nextLine();
            
            if (respuesta.equalsIgnoreCase("s")) {
                if (eliminarDirectorio(archivo)) {
                    System.out.println("✓ Directorio eliminado correctamente");
                } else {
                    System.out.println("✗ No se pudo eliminar el directorio");
                }
            } else {
                System.out.println("Operación cancelada");
            }
        } else {
            // Es un fichero, mostrar información antes de eliminar
            System.out.println("\nInformación del fichero:");
            System.out.println("  - Nombre: " + archivo.getName());
            System.out.println("  - Tamaño: " + archivo.length() + " bytes");
            System.out.println("  - Ruta: " + archivo.getAbsolutePath());
            
            System.out.print("\n¿Estás seguro de que deseas eliminar este fichero? (s/n): ");
            String confirmacion = scanner.nextLine();
            
            if (confirmacion.equalsIgnoreCase("s")) {
                if (archivo.delete()) {
                    System.out.println("✓ Fichero eliminado correctamente");
                } else {
                    System.out.println("✗ No se pudo eliminar el fichero");
                }
            } else {
                System.out.println("Operación cancelada");
            }
        }
        
        scanner.close();
    }
    
    // Método para eliminar directorio recursivamente
    private static boolean eliminarDirectorio(File directorio) {
        File[] archivos = directorio.listFiles();
        if (archivos != null) {
            for (File archivo : archivos) {
                if (archivo.isDirectory()) {
                    eliminarDirectorio(archivo);
                } else {
                    archivo.delete();
                }
            }
        }
        return directorio.delete();
    }
}