/// <summary>
/// Propuesto 42: Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primeros números naturales.
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto42
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese N: ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            long suma = 0;
            int cantidad = 0;
            for (int i = 1; i <= n; i++)
            {
                if (i % 3 == 0 && i % 5 == 0)
                {
                    suma += i;
                    cantidad++;
                }
            }
            Console.WriteLine($"\nCantidad de divisibles por 3 y 5: {cantidad}");
            Console.WriteLine($"Suma de divisibles por 3 y 5: {suma}");
        }
    }
}
