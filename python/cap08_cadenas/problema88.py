"""
Problema 88: Dado un carácter devolver su código ASCII.
"""

def main():
    c = input("Caracter: ")
    a = ord(c[0]) if c else 0
    print()
    print(f"ASCII: {a}")

if __name__ == '__main__':
    main()
