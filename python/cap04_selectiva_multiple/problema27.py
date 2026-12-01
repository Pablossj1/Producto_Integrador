"""
Problema 27: Dado un número entero de un dígito (de 0 al 9), devolver el número en letras.
"""

def main():
    n = int(input("Numero: "))
    letras = {
        0: "CERO", 1: "UNO", 2: "DOS", 3: "TRES", 4: "CUATRO",
        5: "CINCO", 6: "SEIS", 7: "SIETE", 8: "OCHO", 9: "NUEVE"
    }
    l = letras.get(n, "")
    print(f"\nLetra: {l}")

if __name__ == "__main__":
    main()
