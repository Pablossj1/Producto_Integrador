/// <summary>
/// Problema 99: Dado un número, determinar cuántos dígitos tiene. Cree una función para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema99
    {
        public static int CantidadDigitos(int num)
        {
            int c = 0;
            while (num > 0)
            {
                num = num / 10;
                c += 1;
            }
            return c;
        }

        static void Main(string[] args)
        {
            Console.Write("Numero: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            int c = CantidadDigitos(n);
            Console.WriteLine();
            Console.WriteLine($"Cant. Digitos: {c}");
        }
    }
}
