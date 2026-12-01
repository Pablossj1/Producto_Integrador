/// <summary>
/// Propuesto 49: Obtenga la cantidad de los números primos de n cifras.
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto49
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
                    if (num >= 2)
                    {
                        bool esPrimo = true;
                        for (long d = 2; d * d <= num; d++)
                        {
                            if (num % d == 0)
                            {
                                esPrimo = false;
                                break;
                            }
                        }
                        if (esPrimo)
                        {
                            cantidad++;
                        }
                    }
                }
            }
            Console.WriteLine($"\nCantidad de numeros primos de {n} cifras: {cantidad}");
        }
    }
}
