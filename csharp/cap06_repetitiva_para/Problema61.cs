namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 61: Hallar el cuadrado de un número usando relación N^2 = 1 + 3 + 5 + ... + (2N-1).
/// </summary>
using System;

public class Problema61 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int c = 0;
        for (int i = 1; i <= n; i++) {
            c += (2 * i - 1);
        }
        Console.WriteLine($"\nCuadrado: {c}");
    }
}
}
