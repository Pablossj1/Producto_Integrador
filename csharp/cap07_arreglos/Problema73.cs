/// <summary>
/// Problema 73: Dados 5 números y un divisor, determinar cuantos números múltiplos hay del divisor en los 5 números ingresados.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema73
    {
        static void Main(string[] args)
        {
            int[] n = new int[5];
            for (int i = 0; i <= 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Console.Write("Divisor: ");
            int d = int.Parse(Console.ReadLine() ?? "1");
            int c = 0;
            for (int i = 0; i <= 4; i++)
            {
                if (n[i] % d == 0)
                {
                    c += 1;
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Cantidad: {c}");
        }
    }
}
