"""
Problema 13: Dado un caracter determinar si es una vocal.
"""

def main():
    c = input("Caracter: ").strip()
    c0 = c[0] if len(c) > 0 else ' '
    if c0 in ['a', 'A', 'e', 'E', 'i', 'I', 'o', 'O', 'u', 'U']:
        r = "ES VOCAL"
    else:
        r = "NO ES VOCAL"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
