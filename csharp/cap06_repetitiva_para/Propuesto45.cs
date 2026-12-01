/// <summary>
/// Propuesto 45: Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para).
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto45
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese inicio del rango (a): ");
            int a = int.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese fin del rango (b): ");
            int b = int.Parse(Console.ReadLine() ?? "0");
            if (a > b)
            {
                int temp = a;
                a = b;
                b = temp;
            }
            int cantidad = 0;
            for (int i = a; i <= b; i++)
            {
                if (i >= 0)
                {
                    int temp = i;
                    int inv = 0;
                    while (temp > 0)
                    {
                        inv = inv * 10 + (temp % 10);
                        temp /= 10;
                    }
                    if (inv == i)
                    {
                        cantidad++;
                    }
                }
            }
            Console.WriteLine($"\nCantidad de numeros capicua: {cantidad}");
        }
    }
}
