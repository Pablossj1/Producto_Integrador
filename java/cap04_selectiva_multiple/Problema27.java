package cap04_selectiva_multiple;

/**
 * Problema 27: Dado un número entero de un dígito (de 0 al 9), devolver el número en letras.
 */
import java.util.Scanner;

public class Problema27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        String l = "";
        switch (n) {
            case 0: l = "CERO"; break;
            case 1: l = "UNO"; break;
            case 2: l = "DOS"; break;
            case 3: l = "TRES"; break;
            case 4: l = "CUATRO"; break;
            case 5: l = "CINCO"; break;
            case 6: l = "SEIS"; break;
            case 7: l = "SIETE"; break;
            case 8: l = "OCHO"; break;
            case 9: l = "NUEVE"; break;
        }
        System.out.println("\nLetra: " + l);
        scanner.close();
    }
}
