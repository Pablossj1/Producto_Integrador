namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 64: Calcular suma de la serie s = 1/2 + 2/3 + 3/4 + ... + (n-1)/n.
/// </summary>
using System;

public class Problema64 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        float s = 0;
        for (int i = 1; i <= n - 1; i++) {
            s += (float) i / (i + 1);
        }
        Console.WriteLine($"\nSuma: {s}");
    }
}
}
