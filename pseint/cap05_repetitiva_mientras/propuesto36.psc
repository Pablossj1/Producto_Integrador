// Propuesto 36: Dado un número entero, determinar cuál es el porcentaje de dígitos pares, impares y neutros (0).
Algoritmo Propuesto36
    Definir n, temp, dig, pares, impares, neutros, total Como Entero
    Definir p_pares, p_impares, p_neutros Como Real
    Escribir "Numero entero: "
    Leer n
    temp <- Abs(n)
    pares <- 0
    impares <- 0
    neutros <- 0
    Si temp = 0 Entonces
        neutros <- 1
    SiNo
        Mientras temp > 0 Hacer
            dig <- temp MOD 10
            Si dig = 0 Entonces
                neutros <- neutros + 1
            SiNo
                Si dig MOD 2 = 0 Entonces
                    pares <- pares + 1
                SiNo
                    impares <- impares + 1
                FinSi
            FinSi
            temp <- Trunc(temp / 10)
        FinMientras
    FinSi
    total <- pares + impares + neutros
    p_pares <- (pares * 100) / total
    p_impares <- (impares * 100) / total
    p_neutros <- (neutros * 100) / total
    Escribir "Porcentaje de digitos pares: ", p_pares, "%"
    Escribir "Porcentaje de digitos impares: ", p_impares, "%"
    Escribir "Porcentaje de digitos neutros (0): ", p_neutros, "%"
FinAlgoritmo
