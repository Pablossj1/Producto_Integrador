// Propuesto 33: Calcular la suma y el producto de los N primeros números naturales múltiplos de 3 (3, 6, 9, ..., 3*N).
Algoritmo Propuesto33
    Definir n, i, mult, suma, producto Como Entero
    Escribir "Cantidad N de multiplos de 3: "
    Leer n
    suma <- 0
    Si n > 0 Entonces
        producto <- 1
    SiNo
        producto <- 0
    FinSi
    i <- 1
    Mientras i <= n Hacer
        mult <- 3 * i
        suma <- suma + mult
        producto <- producto * mult
        i <- i + 1
    FinMientras
    Escribir "Suma: ", suma
    Escribir "Producto: ", producto
FinAlgoritmo
