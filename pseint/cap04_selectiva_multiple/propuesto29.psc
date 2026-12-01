// Propuesto 29: Obtener ciudad que visitará según sexo y puntaje.
Algoritmo Propuesto29
    Definir sexo, ciudad Como Cadena
    Definir puntaje Como Entero
    Escribir "Sexo (M=Masculino, F=Femenino): "
    Leer sexo
    Escribir "Puntaje: "
    Leer puntaje
    ciudad <- "No aplica"
    Segun Mayusculas(sexo) Hacer
        "M":
            Si puntaje >= 18 Y puntaje <= 35 Entonces
                ciudad <- "Arequipa"
            SiNo
                Si puntaje >= 36 Y puntaje <= 75 Entonces
                    ciudad <- "Cuzco"
                SiNo
                    Si puntaje > 75 Entonces
                        ciudad <- "Iquitos"
                    FinSi
                FinSi
            FinSi
        "F":
            Si puntaje >= 18 Y puntaje <= 35 Entonces
                ciudad <- "Cuzco"
            SiNo
                Si puntaje >= 36 Y puntaje <= 75 Entonces
                    ciudad <- "Iquitos"
                SiNo
                    Si puntaje > 75 Entonces
                        ciudad <- "Arequipa"
                    FinSi
                FinSi
            FinSi
    FinSegun
    Escribir "Ciudad a visitar: ", ciudad
FinAlgoritmo
