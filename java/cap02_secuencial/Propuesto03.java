package cap02_secuencial;

/**
 * Propuesto 3: Descomponer milímetros en metros, decímetros, centímetros y milímetros
 */
import java.util.Scanner;

public class Propuesto03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de milímetros: ");
        int totalMm = sc.nextInt();
        int metros = totalMm / 1000;
        int resto = totalMm % 1000;
        int decimetros = resto / 100;
        resto %= 100;
        int centimetros = resto / 10;
        int milimetros = resto % 10;
        System.out.println("Metros: " + metros);
        System.out.println("Decímetros: " + decimetros);
        System.out.println("Centímetros: " + centimetros);
        System.out.println("Milímetros: " + milimetros);
        sc.close();
    }
}
