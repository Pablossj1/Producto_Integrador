"""
Problema 22: Descuento o recargo según tipo de cliente (G/A) y forma de pago (C/P).
"""

def main():
    DESC_G = 0.15
    DESC_A = 0.2
    REC_G = 0.1
    REC_A = 0.05

    mc = float(input("Monto de compra: "))
    tc = input("Tipo de cliente: ").strip().upper()
    fp = input("Forma de pago: ").strip().upper()

    if tc == 'G':
        if fp == 'C':
            m = mc * DESC_G
            tp = mc - m
            r = "DESCUENTO 15%"
        else:
            m = mc * REC_G
            tp = mc + m
            r = "RECARGO 10%"
    else:
        if fp == 'C':
            m = mc * DESC_A
            tp = mc - m
            r = "DESCUENTO 20%"
        else:
            m = mc * REC_A
            tp = mc + m
            r = "RECARGO 5%"

    print(f"\n{r}: {m}")
    print(f"Total a pagar: {tp}")

if __name__ == "__main__":
    main()
