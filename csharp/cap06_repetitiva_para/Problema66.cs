namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 66: Hallar cuántos múltiplos de M hay en un rango de números enteros.
/// </summary>
using System;

public class Problema66 {
    public static void Main(string[] args) {
        Console.Write("Num. Inicial: ");
        int ni = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Num. Final: ");
        int nf = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Num. Multiplo: ");
        int nm = int.Parse(Console.ReadLine() ?? "1");
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % nm == 0) {
                c += 1;
            }
        }
        Console.WriteLine($"\nCantidad: {c}");
    }
}
}
