/// <summary>
/// Problema 75: Busque un número en 7 números ingresados; determine la posición y si existe o no el número buscado. Use el método de búsqueda secuencial.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema75
    {
        static void Main(string[] args)
        {
            int[] n = new int[7];
            for (int i = 0; i <= 6; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Console.Write("Numero a buscar: ");
            int nb = int.Parse(Console.ReadLine() ?? "0");
            string r = "NO EXISTE";
            int p = -1;
            for (int i = 0; i <= 6; i++)
            {
                if (n[i] == nb)
                {
                    r = "EXISTE";
                    p = i;
                    break;
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Respuesta: {r}");
            Console.WriteLine($"Posicion: {p}");
        }
    }
}
