"""
Problema 40: Convierta a números romanos, números menores a 4000.
"""

def main():
    n = int(input("Numero: "))
    r = ""
    if n <= 3999:
        u = n % 10
        n //= 10
        d = n % 10
        n //= 10
        c = n % 10
        n //= 10
        m = n % 10

        miles = {1: "M", 2: "MM", 3: "MMM"}
        centenas = {1: "C", 2: "CC", 3: "CCC", 4: "CD", 5: "D", 6: "DC", 7: "DCC", 8: "DCCC", 9: "CM"}
        decenas = {1: "X", 2: "XX", 3: "XXX", 4: "XL", 5: "L", 6: "LX", 7: "LXX", 8: "LXXX", 9: "XC"}
        unidades = {1: "I", 2: "II", 3: "III", 4: "IV", 5: "V", 6: "VI", 7: "VII", 8: "VIII", 9: "IX"}

        r += miles.get(m, "")
        r += centenas.get(c, "")
        r += decenas.get(d, "")
        r += unidades.get(u, "")

    print(f"\nRomano: {r}")

if __name__ == "__main__":
    main()
