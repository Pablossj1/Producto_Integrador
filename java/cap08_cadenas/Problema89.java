package cap08_cadenas;

/**
 * Problema 89: Al ingresar una letra determine si es una vocal.
 */
import java.util.Scanner;

public class Problema89 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Letra: ");
        String s = scanner.next();
        char l = Character.toUpperCase(s.charAt(0));
        String r;
        if (l == 'A' || l == 'E' || l == 'I' || l == 'O' || l == 'U') {
            r = "ES VOCAL";
        } else {
            r = "NO ES VOCAL";
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
        scanner.close();
    }
}
