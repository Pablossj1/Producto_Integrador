"""
Propuesto 78: Invertir un número entero usando una función
"""

def invertir_numero(numero):
    signo = -1 if numero < 0 else 1
    n = abs(numero)
    invertido = 0
    while n > 0:
        invertido = invertido * 10 + (n % 10)
        n //= 10
    return signo * invertido


def main():
    numero = int(input("Ingrese un número entero: "))
    print(f"Número invertido: {invertir_numero(numero)}")


if __name__ == '__main__':
    main()
