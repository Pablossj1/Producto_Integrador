package cap04_selectiva_multiple;

/**
 * Problema 29: Dada una letra, determinar si es una vocal.
 */
import java.util.Scanner;

public class Problema29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Letra: ");
        String entrada = scanner.next();
        char l = entrada.length() > 0 ? entrada.charAt(0) : ' ';
        String r;
        if (l == 'a' || l == 'A')
            r = "ES VOCAL";
        else if (l == 'e' || l == 'E')
            r = "ES VOCAL";
        else if (l == 'i' || l == 'I')
            r = "ES VOCAL";
        else if (l == 'o' || l == 'O')
            r = "ES VOCAL";
        else if (l == 'u' || l == 'U')
            r = "ES VOCAL";
        else
            r = "NO ES VOCAL";
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
