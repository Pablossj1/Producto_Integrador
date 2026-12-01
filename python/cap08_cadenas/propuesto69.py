"""
Propuesto 69: Encriptar una frase sumando 2 posiciones ASCII
"""

def main():
    frase = input("Ingrese la frase a encriptar: ")
    encriptada = "".join(chr(ord(c) + 2) for c in frase)
    print(f"Frase encriptada: {encriptada}")


if __name__ == '__main__':
    main()
