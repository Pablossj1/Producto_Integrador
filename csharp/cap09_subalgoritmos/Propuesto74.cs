/// <summary>
/// Propuesto 74: Suma de dígitos pares e impares de un número usando un procedimiento
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto74
    {
        static void SumarDigitos(int numero, out int sumaPares, out int sumaImpares)
        {
            int n = Math.Abs(numero);
            sumaPares = 0;
            sumaImpares = 0;
            while (n > 0)
            {
                int d = n % 10;
                if (d % 2 == 0)
                    sumaPares += d;
                else
                    sumaImpares += d;
                n /= 10;
            }
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese un número entero: ");
            int numero = int.Parse(Console.ReadLine() ?? "0");
            SumarDigitos(numero, out int sumaPares, out int sumaImpares);
            Console.WriteLine($"Suma de dígitos pares: {sumaPares}");
            Console.WriteLine($"Suma de dígitos impares: {sumaImpares}");
        }
    }
}
