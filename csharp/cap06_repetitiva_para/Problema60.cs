namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 60: Obtener la suma de pares e impares de los primeros N números enteros positivos (Para).
/// </summary>
using System;

public class Problema60 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int sp = 0, si = 0;
        for (int i = 1; i <= n; i += 2) {
            si += i;
        }
        for (int i = 2; i <= n; i += 2) {
            sp += i;
        }
        Console.WriteLine($"\nSuma pares: {sp}");
        Console.WriteLine($"Suma impares: {si}");
    }
}
}
