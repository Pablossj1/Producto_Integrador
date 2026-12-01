"""
Problema 90: Dado un carácter, determine si es una letra, número o símbolo.
"""

def main():
    c = input("Caracter: ")
    ch = c[0] if c else " "
    a = ord(ch.upper())
    if 48 <= a <= 57:
        r = "ES NUMERO"
    elif 65 <= a <= 90:
        r = "ES LETRA"
    else:
        r = "ES SIMBOLO"
    print()
    print(f"Resultado: {r}")

if __name__ == '__main__':
    main()
