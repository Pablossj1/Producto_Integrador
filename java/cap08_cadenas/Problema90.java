package cap08_cadenas;

/**
 * Problema 90: Dado un carácter, determine si es una letra, número o símbolo.
 */
import java.util.Scanner;

public class Problema90 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Caracter: ");
        String s = scanner.next();
        char c = Character.toUpperCase(s.charAt(0));
        int a = (int) c;
        String r;
        if (a >= 48 && a <= 57) {
            r = "ES NUMERO";
        } else if (a >= 65 && a <= 90) {
            r = "ES LETRA";
        } else {
            r = "ES SIMBOLO";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
        scanner.close();
    }
}
