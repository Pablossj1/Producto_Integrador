/// <summary>
/// Propuesto 47: Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n).
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto47
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese x: ");
            double x = double.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese n: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            double s = 1.0;
            double pot = 1.0;
            double fact = 1.0;
            for (int i = 1; i <= n; i++)
            {
                pot *= x;
                fact *= i;
                s += pot / fact;
            }
            Console.WriteLine($"\nSuma de la serie (s): {s:F6}");
        }
    }
}
