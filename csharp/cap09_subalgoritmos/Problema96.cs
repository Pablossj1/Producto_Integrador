/// <summary>
/// Problema 96: Dados dos números enteros, hallar la suma. Cree una función para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema96
    {
        public static int Sumar(int num1, int num2)
        {
            return num1 + num2;
        }

        static void Main(string[] args)
        {
            Console.Write("Numero 1: ");
            int n1 = int.Parse(Console.ReadLine() ?? "0");
            Console.Write("Numero 2: ");
            int n2 = int.Parse(Console.ReadLine() ?? "0");
            int s = Sumar(n1, n2);
            Console.WriteLine();
            Console.WriteLine($"Suma: {s}");
        }
    }
}
