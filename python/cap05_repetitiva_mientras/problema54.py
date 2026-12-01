"""
Problema 54: Dado un número y su base, determine si el número pertenece a la base ingresada (Mientras).
"""

def main():
    n = int(input("Numero: "))
    b = int(input("Base: "))
    flag = True
    temp = n
    while temp > 0:
        d = temp % 10
        temp //= 10
        if d >= b:
            flag = False
            break

    if flag:
        r = "BASE CORRECTA"
    else:
        r = "BASE INCORRECTA"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
