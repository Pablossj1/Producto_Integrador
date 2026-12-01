package cap08_cadenas;

/**
 * Problema 94: Dada una frase, devolver la frase sin espacio en blancos.
 */
import java.util.Scanner;

public class Problema94 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Frase: ");
        String f1 = scanner.nextLine();
        String f2 = f1.replace(" ", "");
        System.out.println();
        System.out.println("Frase sin espacios: " + f2);
        scanner.close();
    }
}
