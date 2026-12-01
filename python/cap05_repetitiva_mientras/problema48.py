"""
Problema 48: Dados 2 números, diga si son amigos (Mientras).
"""

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))

    s1 = 0
    i = 1
    while i <= n1 // 2:
        if n1 % i == 0:
            s1 += i
        i += 1

    s2 = 0
    i = 1
    while i <= n2 // 2:
        if n2 % i == 0:
            s2 += i
        i += 1

    if n1 == s2 and n2 == s1:
        r = "SON AMIGOS"
    else:
        r = "NO SON AMIGOS"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
