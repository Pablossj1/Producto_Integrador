/// <summary>
/// Propuesto 44: Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con 0 y 1).
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto44
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese N: ");
            long n = long.Parse(Console.ReadLine() ?? "0");
            long suma = 0;
            int cantidad = 0;
            Console.Write("\nSerie:");
            for (long a = 0, b = 1; a < n; )
            {
                Console.Write($" {a}");
                suma += a;
                cantidad++;
                long siguiente = a + b;
                a = b;
                b = siguiente;
            }
            Console.WriteLine($"\nCantidad: {cantidad}");
            Console.WriteLine($"Suma: {suma}");
        }
    }
}
