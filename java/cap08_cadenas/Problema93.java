package cap08_cadenas;

/**
 * Problema 93: Determine cuántas veces se repite una letra en una frase dada.
 */
import java.util.Scanner;

public class Problema93 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Frase: ");
        String f = scanner.nextLine();
        System.out.print("Letra: ");
        String l = scanner.nextLine();
        char target = Character.toUpperCase(l.charAt(0));
        int c = 0;
        for (int i = 0; i <= f.length() - 1; i++) {
            if (Character.toUpperCase(f.charAt(i)) == target) {
                c++;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
        scanner.close();
    }
}
