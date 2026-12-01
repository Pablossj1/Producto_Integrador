"""
Problema 74: Dados 5 números, obtener la cantidad de números primos ingresados.
"""

def main():
    n = [0] * 5
    for i in range(5):
        n[i] = int(input(f"Numero {i + 1}: "))
    c = 0
    for i in range(5):
        val = n[i]
        if val > 1:
            flag = True
            for j in range(2, val // 2 + 1):
                if val % j == 0:
                    flag = False
                    break
            if flag:
                c += 1
    print()
    print(f"Cantidad: {c}")

if __name__ == '__main__':
    main()
