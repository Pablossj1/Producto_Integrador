"""
Problema 28: Dados dos números enteros y un operador (+, -, * y /), devolver la operación de los dos números.
"""

def main():
    op = input("Operacion: ").strip()
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))
    r = 0
    if op == '+':
        r = n1 + n2
    elif op == '-':
        r = n1 - n2
    elif op == '*':
        r = n1 * n2
    elif op == '/':
        if n2 != 0:
            r = n1 // n2
        else:
            r = 0
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
