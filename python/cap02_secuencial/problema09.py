"""
Problema 9: Crear un programa para encontrar el área de un círculo.
"""

def main():
    PI = 3.14159
    r = float(input("Radio: "))
    a = PI * (r ** 2)
    print(f"\nArea: {a:.4f}")

if __name__ == "__main__":
    main()
