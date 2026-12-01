namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 68: Determine si un número es primo (Para).
/// </summary>
using System;

public class Problema68 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        bool flag = true;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
        string r;
        if (flag && n > 1) {
            r = "ES PRIMO";
        } else {
            r = "NO ES PRIMO";
        }
        Console.WriteLine($"\nRespuesta: {r}");
    }
}
}
