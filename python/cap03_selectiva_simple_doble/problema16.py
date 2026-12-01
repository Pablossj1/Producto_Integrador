"""
Problema 16: Dados tres números enteros, devolver el número mayor.
"""

def main():
    n1 = int(input("Numero 1: "))
    n2 = int(input("Numero 2: "))
    n3 = int(input("Numero 3: "))
    if n1 > n2:
        if n1 > n3:
            m = n1
        else:
            m = n3
    else:
        if n2 > n3:
            m = n2
        else:
            m = n3
    print(f"\nMayor: {m}")

if __name__ == "__main__":
    main()
