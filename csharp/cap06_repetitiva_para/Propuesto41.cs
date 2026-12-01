/// <summary>
/// Propuesto 41: Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N).
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto41
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese N: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            long sumaCuadrados = 0;
            long sumaCubos = 0;
            for (int i = 1; i <= n; i++)
            {
                sumaCuadrados += (long)i * i;
                sumaCubos += (long)i * i * i;
            }
            Console.WriteLine($"\nSuma de cuadrados: {sumaCuadrados}");
            Console.WriteLine($"Suma de cubos: {sumaCubos}");
        }
    }
}
