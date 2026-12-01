package cap08_cadenas;

/**
 * Problema 86: Dado un nombre, obtener la cantidad de caracteres que contiene.
 */
import java.util.Scanner;

public class Problema86 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nom = scanner.nextLine();
        int can = nom.length();
        System.out.println();
        System.out.println("Cantidad: " + can);
        scanner.close();
    }
}
