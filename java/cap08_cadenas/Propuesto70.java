package cap08_cadenas;

/**
 * Propuesto 70: Desencriptar una frase restando 2 posiciones ASCII
 */
import java.util.Scanner;

public class Propuesto70 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la frase encriptada: ");
        String frase = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < frase.length(); i++) {
            sb.append((char) (frase.charAt(i) - 2));
        }
        System.out.println("Frase desencriptada: " + sb.toString());
        sc.close();
    }
}
