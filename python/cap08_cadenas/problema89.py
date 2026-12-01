"""
Problema 89: Al ingresar una letra determine si es una vocal.
"""

def main():
    l = input("Letra: ")
    ch = l.upper() if l else ""
    if ch in ('A', 'E', 'I', 'O', 'U'):
        r = "ES VOCAL"
    else:
        r = "NO ES VOCAL"
    print()
    print(f"Respuesta: {r}")

if __name__ == '__main__':
    main()
