"""
Propuesto 68: Determinar cuántas palabras se repiten en una frase
"""

def main():
    frase = input("Ingrese una frase: ")
    palabras = frase.lower().split()
    frecuencias = {}
    for p in palabras:
        frecuencias[p] = frecuencias.get(p, 0) + 1
    repetidas = sum(1 for count in frecuencias.values() if count > 1)
    print(f"Cantidad de palabras que se repiten: {repetidas}")


if __name__ == '__main__':
    main()
