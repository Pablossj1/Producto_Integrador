"""
Propuesto 9: Área y perímetro de un rectángulo
"""

def main():
    base = float(input("Ingrese la base del rectángulo: "))
    altura = float(input("Ingrese la altura del rectángulo: "))
    area = base * altura
    perimetro = 2 * (base + altura)
    print(f"Área: {area:.2f}")
    print(f"Perímetro: {perimetro:.2f}")


if __name__ == '__main__':
    main()
