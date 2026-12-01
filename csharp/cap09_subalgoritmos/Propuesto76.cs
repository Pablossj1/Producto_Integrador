/// <summary>
/// Propuesto 76: Área de un rectángulo usando una función
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto76
    {
        static double AreaRectangulo(double baseRect, double altura)
        {
            return baseRect * altura;
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese la base del rectángulo: ");
            double baseRect = double.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese la altura del rectángulo: ");
            double altura = double.Parse(Console.ReadLine() ?? "0");
            double area = AreaRectangulo(baseRect, altura);
            Console.WriteLine($"Área del rectángulo: {area:F2}");
        }
    }
}
