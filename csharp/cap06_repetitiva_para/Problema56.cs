namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 56: Obtener la suma de los primeros N números naturales positivos (Para).
/// </summary>
using System;

public class Problema56 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int s = 0;
        for (int i = 1; i <= n; i++) {
            s += i;
        }
        Console.WriteLine($"\nSuma: {s}");
    }
}
}
