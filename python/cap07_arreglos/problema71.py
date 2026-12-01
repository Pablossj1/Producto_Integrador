"""
Problema 71: Dados 5 números, obtener la suma.
"""

def main():
    n = [0] * 5
    for i in range(5):
        n[i] = int(input(f"Numero {i + 1}: "))
    s = sum(n)
    print()
    print(f"Suma: {s}")

if __name__ == '__main__':
    main()
