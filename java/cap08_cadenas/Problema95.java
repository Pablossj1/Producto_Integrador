package cap08_cadenas;

/**
 * Problema 95: Dada una frase, devuelva los espacios en blanco de la frase con *.
 */
import java.util.Scanner;

public class Problema95 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Frase: ");
        String f1 = scanner.nextLine();
        String f2 = f1.replace(' ', '*');
        System.out.println();
        System.out.println("Frase encriptada: " + f2);
        scanner.close();
    }
}
