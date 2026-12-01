"""
Propuesto 79: Determinar si una palabra es palíndromo usando una función
"""

def es_palindromo(palabra):
    limpia = palabra.strip().lower()
    return len(limpia) > 0 and limpia == limpia[::-1]


def main():
    palabra = input("Ingrese una palabra: ")
    if es_palindromo(palabra):
        print(f"La palabra '{palabra.strip()}' ES palíndromo.")
    else:
        print(f"La palabra '{palabra.strip()}' NO es palíndromo.")


if __name__ == '__main__':
    main()
