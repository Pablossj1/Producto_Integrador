"""
Propuesto 35: Se requiere saber si existe un determinado dígito en un número dado.
"""

def main():
    n = int(input("Numero entero: "))
    d = int(input("Digito a buscar (0-9): "))
    temp = abs(n)
    existe = False

    if temp == 0:
        existe = (d == 0)
    else:
        while temp > 0 and not existe:
            if temp % 10 == d:
                existe = True
            temp //= 10

    if existe:
        print(f"\nEl digito {d} SI existe en el numero {n}.")
    else:
        print(f"\nEl digito {d} NO existe en el numero {n}.")

if __name__ == '__main__':
    main()
