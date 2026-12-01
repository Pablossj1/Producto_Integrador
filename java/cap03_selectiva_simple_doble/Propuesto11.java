package cap03_selectiva_simple_doble;

/**
 * Propuesto 11: Determinar si una persona es mayor o menor de edad
 */
import java.util.Scanner;

public class Propuesto11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad de la persona: ");
        int edad = sc.nextInt();
        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }
        sc.close();
    }
}
