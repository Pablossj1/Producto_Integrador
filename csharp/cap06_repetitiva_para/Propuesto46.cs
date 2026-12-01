/// <summary>
/// Propuesto 46: Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del divisor con dichas cifras.
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto46
    {
        public static void Main(string[] args)
        {
            Console.Write("Cantidad de cifras: ");
            int cifras = int.Parse(Console.ReadLine() ?? "0");
            Console.Write("Divisor: ");
            int divisor = int.Parse(Console.ReadLine() ?? "1");
            long cantidad = 0;
            if (cifras >= 1 && divisor != 0)
            {
                long inicio = (long)Math.Pow(10, cifras - 1);
                long fin = (long)Math.Pow(10, cifras) - 1;
                for (long i = inicio; i <= fin; i++)
                {
                    if (i % divisor == 0)
                    {
                        cantidad++;
                    }
                }
            }
            Console.WriteLine($"\nCantidad de multiplos de {divisor} con {cifras} cifras: {cantidad}");
        }
    }
}
