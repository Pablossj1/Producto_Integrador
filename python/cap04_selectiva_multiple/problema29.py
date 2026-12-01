"""
Problema 29: Dada una letra, determinar si es una vocal.
"""

def main():
    l = input("Letra: ").strip()
    c = l[0] if len(l) > 0 else ' '
    if c in ['a', 'A', 'e', 'E', 'i', 'I', 'o', 'O', 'u', 'U']:
        r = "ES VOCAL"
    else:
        r = "NO ES VOCAL"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
