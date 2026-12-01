/// <summary>
/// Problema 100: Crear un algoritmo para hallar el factorial de un número. Cree una función para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema100
    {
        public static int Factorial(int num)
        {
            int f = 1;
            for (int i = 1; i <= num; i++)
            {
                f *= i;
            }
            return f;
        }

        static void Main(string[] args)
        {
            Console.Write("Numero: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            int f = Factorial(n);
            Console.WriteLine();
            Console.WriteLine($"Factorial: {f}");
        }
    }
}
