"""
Propuesto 19: Determinar si tres longitudes forman un triángulo
"""

def main():
    a = float(input("Ingrese la longitud del lado a: "))
    b = float(input("Ingrese la longitud del lado b: "))
    c = float(input("Ingrese la longitud del lado c: "))
    es_triangulo = (
        a > 0 and b > 0 and c > 0
        and abs(b - c) < a < b + c
        and abs(a - c) < b < a + c
        and abs(a - b) < c < a + b
    )
    if es_triangulo:
        print("Las longitudes forman un triángulo.")
    else:
        print("Las longitudes NO forman un triángulo.")


if __name__ == '__main__':
    main()
