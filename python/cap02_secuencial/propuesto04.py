"""
Propuesto 4: Calcular c y d mediante fórmulas algebraicas
"""

def main():
    a = float(input("Ingrese el valor de a: "))
    b = float(input("Ingrese el valor de b: "))
    denom = a ** 2 - b ** 2
    if denom == 0:
        print("Error: a^2 - b^2 no puede ser cero.")
        return
    c = (4 * (a ** 4) + 3 * b * a + b ** 2) / denom
    d = (3 * (c ** 2) + a + b) / 4.0
    print(f"c = {c:.4f}")
    print(f"d = {d:.4f}")


if __name__ == '__main__':
    main()
