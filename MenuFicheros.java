import java.io.*;
import java.util.Scanner;

public class MenuFicheros {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion;
        
        do {
            System.out.println("\n=== MANEJO DE FICHEROS EN JAVA ===");
            System.out.println("1. Información de un fichero/directorio");
            System.out.println("2. Mostrar restaurantes con CP que empieza por 6");
            System.out.println("3. Añadir nuevo restaurante");
            System.out.println("4. Crear copia sin restaurantes con CP que empieza por 6");
            System.out.println("5. Borrar fichero");
            System.out.println("6. Salir");
            System.out.print("\nSelecciona una opción: ");
            
            opcion = leerEntero();
            
            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 6:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 6);
    }
    
    private static int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // Aquí van los métodos de cada ejercicio (copiar los códigos anteriores)
    private static void ejercicio1() { /* Código del ejercicio 1 */ }
    private static void ejercicio2() { /* Código del ejercicio 2 */ }
    private static void ejercicio3() { /* Código del ejercicio 3 */ }
    private static void ejercicio4() { /* Código del ejercicio 4 */ }
    private static void ejercicio5() { /* Código del ejercicio 5 */ }
}