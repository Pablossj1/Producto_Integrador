/// <summary>
/// Propuesto 53: Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha ingresado.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto53
    {
        public static void Main(string[] args)
        {
            int[] v = new int[6];
            for (int i = 0; i < 6; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                v[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Console.Write("Ingrese el divisor (n): ");
            int n = int.Parse(Console.ReadLine() ?? "1");
            int cantidad = 0;
            if (n != 0)
            {
                for (int i = 0; i < 6; i++)
                {
                    if (v[i] % n == 0)
                    {
                        cantidad++;
                    }
                }
            }
            Console.WriteLine($"\nCantidad de multiplos de {n}: {cantidad}");
        }
    }
}
