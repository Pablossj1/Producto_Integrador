package cap04_selectiva_multiple;

/**
 * Propuesto 28: Determinar el monto por utilidades según tiempo de servicio y cargo.
 */
import java.util.Scanner;

public class Propuesto28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Anios de servicio: ");
        int anios = scanner.nextInt();
        System.out.print("Cargo (A=Administrador, C=Contador, E=Empleado): ");
        String cargo = scanner.next().trim().toUpperCase();

        int monto = 0;
        switch (cargo) {
            case "A":
                if (anios <= 2) monto = 2000;
                else if (anios <= 5) monto = 2500;
                else if (anios <= 8) monto = 3000;
                else monto = 4000;
                break;
            case "C":
                if (anios <= 2) monto = 1500;
                else if (anios <= 5) monto = 2000;
                else if (anios <= 8) monto = 2500;
                else monto = 3500;
                break;
            case "E":
                if (anios <= 2) monto = 1000;
                else if (anios <= 5) monto = 1500;
                else if (anios <= 8) monto = 2000;
                else monto = 1500;
                break;
        }
        System.out.println("\nMonto de utilidades: " + monto);
        scanner.close();
    }
}
