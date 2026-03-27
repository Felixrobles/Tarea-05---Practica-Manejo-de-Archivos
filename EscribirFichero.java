import java.io.*;

public class EscribirFichero {
    public static void main(String[] args) {
        File fichero = null;
        FileWriter writer = null;
        PrintWriter pw = null;
        try {
            fichero = new File("C:\\\\Users\\\\Felix_robles\\\\OneDrive - Alsicorp\\\\Universidad\\\\Hola.txt");
            writer = new FileWriter(fichero);
            pw = new PrintWriter(writer);
            for (int i = 0; i < 10; i++) {
                pw.println("Linea " + i);
            }
            System.out.println("Archivo escrito exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (null != pw) {
                    pw.close();  // Close PrintWriter first
                }
                if (null != writer) {
                    writer.close();  // Then close FileWriter
                }
                // File object doesn't need to be closed
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}