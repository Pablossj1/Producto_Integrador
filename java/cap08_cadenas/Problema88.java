package cap08_cadenas;

/**
 * Problema 88: Dado un carácter devolver su código ASCII.
 */
import java.util.Scanner;

public class Problema88 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Caracter: ");
        String s = scanner.next();
        char c = s.charAt(0);
        int a = (int) c;
        System.out.println();
        System.out.println("ASCII: " + a);
        scanner.close();
    }
}
