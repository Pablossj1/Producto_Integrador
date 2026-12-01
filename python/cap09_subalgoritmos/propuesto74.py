"""
Propuesto 74: Suma de dígitos pares e impares de un número usando un procedimiento
"""

def sumar_digitos(numero, salida):
    n = abs(numero)
    pares = 0
    impares = 0
    while n > 0:
        d = n % 10
        if d % 2 == 0:
            pares += d
        else:
            impares += d
        n //= 10
    salida["pares"] = pares
    salida["impares"] = impares


def main():
    numero = int(input("Ingrese un número entero: "))
    salida = {"pares": 0, "impares": 0}
    sumar_digitos(numero, salida)
    print(f"Suma de dígitos pares: {salida['pares']}")
    print(f"Suma de dígitos impares: {salida['impares']}")


if __name__ == '__main__':
    main()
