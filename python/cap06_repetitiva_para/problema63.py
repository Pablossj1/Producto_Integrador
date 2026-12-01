"""
Problema 63: Dados 2 números, diga si son amigos o no (Para).
"""

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))

    s1 = 0
    for i in range(1, (n1 // 2) + 1):
        if n1 % i == 0:
            s1 += i

    s2 = 0
    for i in range(1, (n2 // 2) + 1):
        if n2 % i == 0:
            s2 += i

    if n1 == s2 and n2 == s1:
        r = "SON AMIGOS"
    else:
        r = "NO SON AMIGOS"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
