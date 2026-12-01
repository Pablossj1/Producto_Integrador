"""
Propuesto 48: Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!).
"""

def main():
    n = int(input("Cantidad de objetos (n): "))
    perm = 1
    for i in range(1, n + 1):
        perm *= i
    print(f"\nFormas de ordenar {n} objetos ({n}!): {perm}")


if __name__ == '__main__':
    main()
