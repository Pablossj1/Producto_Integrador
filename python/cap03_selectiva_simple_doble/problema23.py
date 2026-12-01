"""
Problema 23: Elabore un algoritmo que resuelva una ecuación de primer grado: ax + b = 0.
"""

def main():
    a = float(input("a: "))
    b = float(input("b: "))
    if a != 0:
        x = -b / a
    else:
        x = 0.0
    print(f"\nx: {x}")

if __name__ == "__main__":
    main()
