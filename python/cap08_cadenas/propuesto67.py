"""
Propuesto 67: Contar cuántas palabras palíndromos hay en una frase
"""

def main():
    frase = input("Ingrese una frase: ")
    palabras = frase.split()
    contador = 0
    for p in palabras:
        limpia = p.lower()
        if limpia == limpia[::-1]:
            contador += 1
    print(f"Cantidad de palabras palíndromos: {contador}")


if __name__ == '__main__':
    main()
