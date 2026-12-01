/// <summary>
/// Propuesto 71: Área y perímetro de un cuadrado usando un procedimiento
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto71
    {
        static void Cuadrado(double lado, out double area, out double perimetro)
        {
            area = lado * lado;
            perimetro = 4 * lado;
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese el lado del cuadrado: ");
            double lado = double.Parse(Console.ReadLine() ?? "0");
            Cuadrado(lado, out double area, out double perimetro);
            Console.WriteLine($"Área: {area:F2}");
            Console.WriteLine($"Perímetro: {perimetro:F2}");
        }
    }
}
