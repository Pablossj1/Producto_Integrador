"""
Propuesto 76: Área de un rectángulo usando una función
"""

def area_rectangulo(base, altura):
    return base * altura


def main():
    base = float(input("Ingrese la base del rectángulo: "))
    altura = float(input("Ingrese la altura del rectángulo: "))
    area = area_rectangulo(base, altura)
    print(f"Área del rectángulo: {area:.2f}")


if __name__ == '__main__':
    main()
