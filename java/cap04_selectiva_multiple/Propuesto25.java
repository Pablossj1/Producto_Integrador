package cap04_selectiva_multiple;

/**
 * Propuesto 25: Política de descuento al sueldo según Tipo de Tarjeta y Sexo. Calcular monto de descuento y sueldo neto.
 */
import java.util.Scanner;

public class Propuesto25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tipo de tarjeta (O=Obrero, E=Empleado): ");
        String tipo = scanner.next().trim().toUpperCase();
        System.out.print("Sexo (H=Hombre, M=Mujer): ");
        String sexo = scanner.next().trim().toUpperCase();
        System.out.print("Sueldo: ");
        double sueldo = scanner.nextDouble();

        double porcentaje = 0.0;
        switch (tipo) {
            case "O":
                if (sexo.equals("H")) porcentaje = 0.15;
                else if (sexo.equals("M")) porcentaje = 0.10;
                break;
            case "E":
                if (sexo.equals("H")) porcentaje = 0.20;
                else if (sexo.equals("M")) porcentaje = 0.15;
                break;
        }

        double descuento = sueldo * porcentaje;
        double sueldoNeto = sueldo - descuento;
        System.out.printf("\nDescuento: %.2f%n", descuento);
        System.out.printf("Sueldo neto: %.2f%n", sueldoNeto);
        scanner.close();
    }
}
