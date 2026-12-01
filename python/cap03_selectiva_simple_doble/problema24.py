"""
Problema 24: Elabore un algoritmo que obtenga las raíces reales de una ecuación de segundo grado.
"""

import math

def main():
    a = float(input("a: "))
    b = float(input("b: "))
    c = float(input("c: "))
    d = (b ** 2) - 4 * a * c
    if a != 0 and d >= 0:
        x1 = (-b + math.sqrt(d)) / (2 * a)
        x2 = (-b - math.sqrt(d)) / (2 * a)
    else:
        x1 = 0.0
        x2 = 0.0
    print(f"\nx1: {x1}")
    print(f"x2: {x2}")

if __name__ == "__main__":
    main()
