/// <summary>
/// Problema 98: Determinar si un número entero es par o impar. Cree un procedimiento para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema98
    {
        public static void ParImpar(int num, ref string res)
        {
            if (num % 2 == 0)
            {
                res = "PAR";
            }
            else
            {
                res = "IMPAR";
            }
        }

        static void Main(string[] args)
        {
            Console.Write("Numero: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            string r = "";
            ParImpar(n, ref r);
            Console.WriteLine();
            Console.WriteLine($"Resultado: {r}");
        }
    }
}
