package cap03_selectiva_simple_doble;

/**
 * Problema 13: Dado un caracter determinar si es una vocal.
 */
import java.util.Scanner;

public class Problema13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Caracter: ");
        String entrada = scanner.next();
        char c = entrada.length() > 0 ? entrada.charAt(0) : ' ';
        String r = "NO ES VOCAL";
        if (c == 'a' || c == 'A' || c == 'e' || c == 'E' || c == 'i' || c == 'I' || c == 'o' || c == 'O' || c == 'u' || c == 'U') {
            r = "ES VOCAL";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
