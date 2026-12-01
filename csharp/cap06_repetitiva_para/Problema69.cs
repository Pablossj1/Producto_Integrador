namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 69: Determine cuántos números primos hay en los primeros N números enteros positivos.
/// </summary>
using System;

public class Problema69 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int c = 0;
        for (int i = 2; i <= n; i++) {
            bool flag = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
            }
        }
        Console.WriteLine($"\nCantidad: {c}");
    }
}
}
