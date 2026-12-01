"""
Problema 101: Dados 5 números, obtener la suma. Cree una función para resolver el problema.
"""

def sumar(num):
    s = 0
    for val in num:
        s += val
    return s

def main():
    n = [0] * 5
    for i in range(5):
        n[i] = int(input(f"Numero {i + 1}: "))
    s = sumar(n)
    print()
    print(f"Suma: {s}")

if __name__ == '__main__':
    main()
