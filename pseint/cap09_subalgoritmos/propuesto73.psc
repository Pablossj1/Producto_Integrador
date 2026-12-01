// Propuesto 73: Etapa de la vida según la edad usando un procedimiento
SubProceso Etapa(edad, etapaVida Por Referencia)
    Si edad < 0 Entonces
        etapaVida <- "Edad inválida";
    SiNo
        Si edad <= 2 Entonces
            etapaVida <- "Bebé";
        SiNo
            Si edad <= 5 Entonces
                etapaVida <- "Niño";
            SiNo
                Si edad <= 12 Entonces
                    etapaVida <- "Puber";
                SiNo
                    Si edad <= 18 Entonces
                        etapaVida <- "Adolescente";
                    SiNo
                        Si edad <= 25 Entonces
                            etapaVida <- "Joven";
                        SiNo
                            Si edad <= 60 Entonces
                                etapaVida <- "Adulto";
                            SiNo
                                etapaVida <- "Anciano";
                            FinSi
                        FinSi
                    FinSi
                FinSi
            FinSi
        FinSi
    FinSi
FinSubProceso

Algoritmo Propuesto73
    Definir edad Como Entero;
    Definir etapaVida Como Cadena;
    Escribir "Ingrese la edad de la persona:";
    Leer edad;
    Etapa(edad, etapaVida);
    Escribir "Etapa de la vida: ", etapaVida;
FinAlgoritmo
