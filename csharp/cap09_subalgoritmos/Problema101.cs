/// <summary>
/// Problema 101: Dados 5 números, obtener la suma. Cree una función para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema101
    {
        public static int Sumar(int[] num)
        {
            int s = 0;
            for (int i = 0; i <= 4; i++)
            {
                s += num[i];
            }
            return s;
        }

        static void Main(string[] args)
        {
            int[] n = new int[5];
            for (int i = 0; i <= 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int s = Sumar(n);
            Console.WriteLine();
            Console.WriteLine($"Suma: {s}");
        }
    }
}
