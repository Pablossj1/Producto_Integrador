/// <summary>
/// Propuesto 78: Invertir un número entero usando una función
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto78
    {
        static int InvertirNumero(int numero)
        {
            int signo = numero < 0 ? -1 : 1;
            int n = Math.Abs(numero);
            int invertido = 0;
            while (n > 0)
            {
                invertido = invertido * 10 + (n % 10);
                n /= 10;
            }
            return signo * invertido;
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese un número entero: ");
            int numero = int.Parse(Console.ReadLine() ?? "0");
            Console.WriteLine($"Número invertido: {InvertirNumero(numero)}");
        }
    }
}
