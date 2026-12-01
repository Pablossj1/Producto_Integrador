"""
Problema 98: Determinar si un número entero es par o impar. Cree un procedimiento para resolver el problema.
"""

def par_impar(num):
    if num % 2 == 0:
        return "PAR"
    else:
        return "IMPAR"

def main():
    n = int(input("Numero: "))
    r = par_impar(n)
    print()
    print(f"Resultado: {r}")

if __name__ == '__main__':
    main()
