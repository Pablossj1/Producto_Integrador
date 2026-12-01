namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 62: Indicar si un número es perfecto o no (Para).
/// </summary>
using System;

public class Problema62 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int s = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                s += i;
            }
        }
        string r;
        if (n == s) {
            r = "PERFECTO";
        } else {
            r = "NO ES PERFECTO";
        }
        Console.WriteLine($"\nResultado: {r}");
    }
}
}
