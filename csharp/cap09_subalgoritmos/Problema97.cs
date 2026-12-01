/// <summary>
/// Problema 97: Dados dos números enteros diferentes, devolver el número mayor. Cree una función para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema97
    {
        public static int Mayor(int n1, int n2)
        {
            int m = 0;
            if (n1 > n2)
            {
                m = n1;
            }
            if (n2 > n1)
            {
                m = n2;
            }
            return m;
        }

        static void Main(string[] args)
        {
            Console.Write("Numero 1: ");
            int n1 = int.Parse(Console.ReadLine() ?? "0");
            Console.Write("Numero 2: ");
            int n2 = int.Parse(Console.ReadLine() ?? "0");
            int m = Mayor(n1, n2);
            Console.WriteLine();
            Console.WriteLine($"Mayor: {m}");
        }
    }
}
