// Propuesto 3: Descomponer milímetros en metros, decímetros, centímetros y milímetros
Algoritmo Propuesto03
    Definir totalMm, metros, decimetros, centimetros, milimetros, resto Como Entero
    Escribir "Ingrese la cantidad de milímetros: "
    Leer totalMm
    metros <- Trunc(totalMm / 1000)
    resto <- totalMm MOD 1000
    decimetros <- Trunc(resto / 100)
    resto <- resto MOD 100
    centimetros <- Trunc(resto / 10)
    milimetros <- resto MOD 10
    Escribir "Metros: ", metros
    Escribir "Decímetros: ", decimetros
    Escribir "Centímetros: ", centimetros
    Escribir "Milímetros: ", milimetros
FinAlgoritmo
