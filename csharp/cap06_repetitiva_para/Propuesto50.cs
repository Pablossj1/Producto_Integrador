/// <summary>
/// Propuesto 50: Obtenga la cantidad de los números capicúas de n cifras.
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto50
    {
        public static void Main(string[] args)
        {
            Console.Write("Cantidad de cifras (n): ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            long cantidad = 0;
            if (n >= 1)
            {
                long inicio = (long)Math.Pow(10, n - 1);
                long fin = (long)Math.Pow(10, n) - 1;
                for (long num = inicio; num <= fin; num++)
                {
                    long temp = num;
                    long inv = 0;
                    while (temp > 0)
                    {
                        inv = inv * 10 + (temp % 10);
                        temp /= 10;
                    }
                    if (inv == num)
                    {
                        cantidad++;
                    }
                }
            }
            Console.WriteLine($"\nCantidad de numeros capicuas de {n} cifras: {cantidad}");
        }
    }
}
