package cap08_cadenas;

/**
 * Propuesto 69: Encriptar una frase sumando 2 posiciones ASCII
 */
import java.util.Scanner;

public class Propuesto69 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la frase a encriptar: ");
        String frase = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < frase.length(); i++) {
            sb.append((char) (frase.charAt(i) + 2));
        }
        System.out.println("Frase encriptada: " + sb.toString());
        sc.close();
    }
}
