package cap08_cadenas;

/**
 * Problema 91: Se desea obtener los N primeros caracteres de un nombre.
 */
import java.util.Scanner;

public class Problema91 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String n = scanner.next();
        System.out.print("Cantidad: ");
        int c = scanner.nextInt();
        String r = n.substring(0, Math.min(c, n.length()));
        System.out.println();
        System.out.println("Respuesta: " + r);
        scanner.close();
    }
}
