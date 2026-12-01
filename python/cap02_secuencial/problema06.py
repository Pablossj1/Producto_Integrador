"""
Problema 6: Dado un número de 5 dígitos, devolver el número en orden inverso.
"""

def main():
    n = int(input("Numero: "))
    r = n % 10
    n = n // 10
    ni = r * 10
    
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    
    r = n % 10
    n = n // 10
    ni = (ni + r) * 10
    
    ni = ni + n
    print(f"\nInverso: {ni}")

if __name__ == "__main__":
    main()
