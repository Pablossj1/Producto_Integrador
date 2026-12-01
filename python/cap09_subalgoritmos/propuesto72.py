"""
Propuesto 72: Promedio de las dos notas mayores usando un procedimiento
"""

def promedio(n1, n2, n3, salida):
    menor = min(n1, n2, n3)
    salida["promedio"] = (n1 + n2 + n3 - menor) / 2.0


def main():
    n1 = float(input("Ingrese la nota 1: "))
    n2 = float(input("Ingrese la nota 2: "))
    n3 = float(input("Ingrese la nota 3: "))
    salida = {"promedio": 0.0}
    promedio(n1, n2, n3, salida)
    print(f"Promedio de las dos notas mayores: {salida['promedio']:.2f}")


if __name__ == '__main__':
    main()
