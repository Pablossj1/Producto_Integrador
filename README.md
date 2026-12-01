# Fundamentos de Programación: Todos los 182 Algoritmos (Resueltos y Propuestos)

Implementación completa de los **182 algoritmos** (102 problemas codificados + 80 problemas propuestos) del libro *"Fundamentos de programación C++: Más de 100 algoritmos codificados"* (por Ricardo Marcelo Villalobos, Editorial Macro) en 5 lenguajes/entornos:

- 🐍 **Python** (102 resueltos + 80 propuestos = **182 algoritmos**)
- ☕ **Java** (102 resueltos + 80 propuestos = **182 algoritmos**)
- 🔷 **C# (.NET)** (102 resueltos + 80 propuestos = **182 algoritmos**)
- 🦀 **Rust** (102 resueltos + 80 propuestos = **182 algoritmos**)
- 📐 **PSeInt (.psc)** (102 resueltos + 80 propuestos = **182 algoritmos**)

**Total: 910 implementaciones completas y verificadas.**

---

## Estructura del Proyecto

```
FundamentosProgramacion/
├── python/                      # 182 scripts de Python (problemaXX.py y propuestoXX.py)
├── java/                        # 182 clases Java (ProblemaXX.java y PropuestoXX.java) + bin/
├── csharp/                      # 182 clases C# (ProblemaXX.cs y PropuestoXX.cs) + .csproj
├── rust/src/                    # 182 módulos Rust (problemaXX.rs y propuestoXX.rs)
├── pseint/                      # 182 pseudocódigos PSeInt (problemaXX.psc y propuestoXX.psc)
└── problems_extracted.json      # Metadatos y código fuente C++ original
```

Cada lenguaje organiza sus archivos en subcarpetas por capítulo:

- `cap02_secuencial/` (Problemas 1–10 y Propuestos 1–10)
- `cap03_selectiva_simple_doble/` (Problemas 11–25 y Propuestos 11–20)
- `cap04_selectiva_multiple/` (Problemas 26–40 y Propuestos 21–30)
- `cap05_repetitiva_mientras/` (Problemas 41–55 y Propuestos 31–40)
- `cap06_repetitiva_para/` (Problemas 56–70 y Propuestos 41–50)
- `cap07_arreglos/` (Problemas 71–85 y Propuestos 51–60)
- `cap08_cadenas/` (Problemas 86–95 y Propuestos 61–70)
- `cap09_subalgoritmos/` (Problemas 96–102 y Propuestos 71–80)

---

## Guía de Ejecución

### 1. Python
```bash
python python/cap02_secuencial/problema01.py
python python/cap02_secuencial/propuesto01.py
```

### 2. Java
Todas las 182 clases Java están compiladas en `java/bin` con 0 errores:
```bash
java -cp java/bin cap02_secuencial.Problema01
java -cp java/bin cap02_secuencial.Propuesto01
```

### 3. C# (.NET)
El proyecto `csharp/FundamentosProgramacion.csproj` compila los 182 algoritmos con 0 errores y 0 advertencias:
```bash
cd csharp
dotnet build
```

### 4. Rust
```bash
rustc rust/src/cap02_secuencial/propuesto01.rs -o propuesto01.exe
./propuesto01.exe
```

### 5. PSeInt
Abra cualquier archivo `.psc` en [PSeInt](http://pseint.sourceforge.net/) o ejecútelo desde terminal.

---

## Parte 1: Índice de Problemas Resueltos (1 al 102)

| # | Capítulo | Enunciado |
|---|---|---|
| 01 | Capítulo 2 | Dados dos números enteros, hallar la suma. |
| 02 | Capítulo 2 | Hallar el cociente y el residuo (resto) de dos números enteros. |
| 03 | Capítulo 2 | Dado el valor de venta de un producto, hallar el IGV (19 %) y el precio de venta. |
| 04 | Capítulo 2 | Hallar la potencia de an, donde «a» y «n» pertenecen a Z+ (números enteros posiƟ vos). |
| 05 | Capítulo 2 | Hallar la radicación de , donde «a» y «n» pertenecen a Z+ (números enteros posiƟ vos). |
| 06 | Capítulo 2 | Dado un número de 5 dígitos, devolver el número en orden inverso. |
| 07 | Capítulo 2 | Determinar la suma de los N primeros números enteros posiƟ vos (Z+) use la siguiente fórmula. |
| 08 | Capítulo 2 | Calcular el interés compuesto generado por un capital depositado durante cierta canƟ dad de ... |
| 09 | Capítulo 2 | Crear un programa para encontrar el área de un círculo, use la fórmula: A = π.r2 • Área (A):... |
| 10 | Capítulo 2 | Crear un programa que permita conver Ɵ r una canƟ dad de segundos en horas, minutos y segundos. |
| 11 | Capítulo 3 | Dados dos números enteros diferentes, devolver el número mayor. |
| 12 | Capítulo 3 | Determinar si un número entero es posiƟ vo, negaƟ vo o neutro. |
| 13 | Capítulo 3 | Dado un caracter determinar si es una vocal. |
| 14 | Capítulo 3 | Determinar si un número es múlƟ plo de 3 y 5. |
| 15 | Capítulo 3 | Determinar si un número entero es par o impar. |
| 16 | Capítulo 3 | Dados tres números enteros, devolver el número mayor. |
| 17 | Capítulo 3 | Dado un número, devolver el doble si el número no es par; caso contrario, el triple. |
| 18 | Capítulo 3 | Dados 3 números, devolver los números en orden ascendente. |
| 19 | Capítulo 3 | Un restaurante ofrece un descuento del 1 0% para consumos de hasta S/.100.00, y un descuento... |
| 20 | Capítulo 3 | Debido a los excelentes resultados, el restaurante decide ampliar sus ofertas de acuerdo a l... |
| 21 | Capítulo 3 | Al ingresar el valor de una temperatura, obtener el Ɵ po de clima según la siguiente tabla. |
| 22 | Capítulo 3 | Un negocio Ɵ ene dos Ɵ pos de cliente: cliente general (G) y cliente a ﬁ liado (A). Recibe d... |
| 23 | Capítulo 3 | Elabore un algoritmo que resuelva una ecuación de primer grado. ax + b = 0 Considerar: si a ... |
| 24 | Capítulo 3 | Elabore un algoritmo que obtenga las raíces reales de una ecuación de segundo grado. ax2 + b... |
| 25 | Capítulo 3 | Dada la hora, minuto y segundo, encuentre la hora del siguiente segundo. |
| 26 | Capítulo 4 | Al ingresar un número entre 1 y 4, devolver la estación del año de acuerdo a la siguiente ta... |
| 27 | Capítulo 4 | Dado un número entero de un dígito (de 0 al 9), devolver el número en letras. |
| 28 | Capítulo 4 | Dados dos números enteros y un operador (+, -, * y /), devolver la operación de los dos núme... |
| 29 | Capítulo 4 | Dada una letra, determinar si en una vocal. |
| 30 | Capítulo 4 | Al ingresar el número de un mes, devolver la estación del año de acuerdo a la siguiente tabla. |
| 31 | Capítulo 4 | Dada la nota promedio de un alumno, obtener la categoría, según la siguiente tabla. Promedio... |
| 32 | Capítulo 4 | Al ingresar el día y el número de un mes, devolver la estación del año de acuerdo a la sigui... |
| 33 | Capítulo 4 | En una universidad se han establecido los siguientes puntajes de ingreso a sus respec Ɵ vas ... |
| 34 | Capítulo 4 | Determine el importe a pagar para el examen de admisión de una universidad, cuyo valor depen... |
| 35 | Capítulo 4 | Dado el número del mes y el año (cuatro dígitos) de una fecha, determinar el nombre del mes ... |
| 36 | Capítulo 4 | Una empresa ha establecido diferentes precios a sus productos, según la calidad. Cree un pro... |
| 37 | Capítulo 4 | Diseñe un algoritmo que cali ﬁ que el puntaje obtenido en el lanzamiento de tres dados en ba... |
| 38 | Capítulo 4 | Dado el día, mes y año, determine si es una fecha correcta; considere los años bisiestos. |
| 39 | Capítulo 4 | Dada una fecha válida, halle la fecha del siguiente día. |
| 40 | Capítulo 4 | Convierta a números romanos, números menores a 4000. |
| 41 | Capítulo 5 | Obtener la suma de los primeros N números naturales posiƟ vos. |
| 42 | Capítulo 5 | Dado un rango de números enteros, obtener la canƟ dad de números enteros que conƟ ene. |
| 43 | Capítulo 5 | Dado un rango de números enteros, obtener la canƟ dad de números pares que conƟ ene. |
| 44 | Capítulo 5 | Obtener la canƟ dad de los primeros N números múlƟ plos de 5. |
| 45 | Capítulo 5 | Dado un número, determinar cuantos dígitos Ɵ ene. |
| 46 | Capítulo 5 | Dado un número, determinar la canƟ dad de dígitos pares que conƟ ene. |
| 47 | Capítulo 5 | Dado un número, devolver el dígito mayor. |
| 48 | Capítulo 5 | Dados 2 números, diga si son amigos; recuerde que dos números son amigos si la suma de los d... |
| 49 | Capítulo 5 | Dado un número, devuelva el inverso del número. |
| 50 | Capítulo 5 | Crear un algoritmo que indique si un número es cubo perfecto (anstrong) o no. Se dice que un... |
| 51 | Capítulo 5 | Obtenga el cociente y el residuo de una división mediante restas sucesivas; por ejemplo, si ... |
| 52 | Capítulo 5 | Determine si un número es capicúa o no; se dice que un número capicúa es aquel que al inverƟ... |
| 53 | Capítulo 5 | Dado un número, determine si se trata de un número primo; recuerde que un número primo es aq... |
| 54 | Capítulo 5 | Dado un número y su base, determine si el número pertenece a la base ingresada. Recuerde que... |
| 55 | Capítulo 5 | Dado un número entero en base 10, converƟ r el número a otra base menor que 10. |
| 56 | Capítulo 6 | Obtener la suma de los primeros N números naturales posiƟ vos. |
| 57 | Capítulo 6 | Dado un rango de números enteros, obtener la canƟ dad de números enteros que conƟ ene. |
| 58 | Capítulo 6 | Dado un rango de números enteros, obtener la canƟ dad de números pares que conƟ ene. |
| 59 | Capítulo 6 | Obtener la canƟ dad de los primeros N números múlƟ plos de 5. |
| 60 | Capítulo 6 | Obtener la suma de pares e impares de los primeros N números enteros posiƟ vos. |
| 61 | Capítulo 6 | Hallar el cuadrado de un número usando la siguiente relación N2 = 1 + 3 + 5 + . . . . . + 2N... |
| 62 | Capítulo 6 | Crear el algoritmo que indique si un número es perfecto o no; se dice que un número es perfe... |
| 63 | Capítulo 6 | Dados 2 números, diga si son amigos o no; recuerde que dos números son amigos si la suma de ... |
| 64 | Capítulo 6 | Escriba un algoritmo que calcule la suma de la siguiente serie, hasta el número entero posiƟ... |
| 65 | Capítulo 6 | Dado un rango numérico entero (número inicial y número ﬁ nal), obtener la can Ɵ dad de númer... |
| 66 | Capítulo 6 | Hallar cuantos múlƟ plos de M hay en un rango de números enteros. |
| 67 | Capítulo 6 | Crear un algoritmo para hallar el factorial de un número; el factorial es el producto de tod... |
| 68 | Capítulo 6 | Determine si un número es primo; se dice que un número es primo si es divisible entre 1 y en... |
| 69 | Capítulo 6 | Determine cuantos números primos hay en los primeros N números enteros posiƟ vos. |
| 70 | Capítulo 6 | Dado un número y un divisor, determine cuál es el número múl Ɵ plo antecesor al número ingre... |
| 71 | Capítulo 7 | Dados 5 números, obtener la suma. |
| 72 | Capítulo 7 | Dados 5 números, obtener el número mayor. |
| 73 | Capítulo 7 | Dados 5 números y un divisor, determinar cuantos números múlƟ plos hay del divisor en los 5 ... |
| 74 | Capítulo 7 | Dados 5 números, obtener la canƟ dad de números primos ingresados. |
| 75 | Capítulo 7 | Busque un número en 7 números ingresados; determine la posición y si existe o no el número b... |
| 76 | Capítulo 7 | Lea 4 números y almacénelos en un vector de llamado «A», y otros 4 números en un vector llam... |
| 77 | Capítulo 7 | Ordene 4 números usando el método de ordenación por intercambio (burbuja). |
| 78 | Capítulo 7 | Ingrese 6 números en un arreglo de dos dimensiones (matriz) de 3x2 y obtenga la suma de los ... |
| 79 | Capítulo 7 | Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada co... |
| 80 | Capítulo 7 | Almacene en una matriz de 3x2, 6 números y obtenga la canƟ dad de pares e impares. |
| 81 | Capítulo 7 | Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el núme... |
| 82 | Capítulo 7 | Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz. |
| 83 | Capítulo 7 | Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado. |
| 84 | Capítulo 7 | Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna. |
| 85 | Capítulo 7 | Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados. |
| 86 | Capítulo 8 | Dado un nombre, obtener la canƟ dad de caracteres que conƟ ene. |
| 87 | Capítulo 8 | Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma... |
| 88 | Capítulo 8 | Dado un carácter devolver su código ASCII. |
| 89 | Capítulo 8 | Al ingresar una letra determine si es una vocal. |
| 90 | Capítulo 8 | Dado un carácter, determine si es una letra, número o símbolo. |
| 91 | Capítulo 8 | Se desea obtener los N primeros caracteres de un nombre. |
| 92 | Capítulo 8 | Según las siguientes especiﬁ caciones, genere un código basado en el nombre ingresado. Espec... |
| 93 | Capítulo 8 | Determine cuántas veces se repite una letra en una frase dada. |
| 94 | Capítulo 8 | Dada una frase, devolver la frase sin espacio en blancos. |
| 95 | Capítulo 8 | Dada una frase, devuelva los espacios en blanco de la frase con *. |
| 96 | Capítulo 9 | Dados dos números enteros, hallar la suma. Cree una función para resolver el problema. Sumar... |
| 97 | Capítulo 9 | Dados dos números enteros diferentes, devolver el número mayor. Cree una función para resolv... |
| 98 | Capítulo 9 | Determinar si un número entero es par o impar. Cree un procedimiento para resolver el proble... |
| 99 | Capítulo 9 | Dado un número, determinar cuántos dígitos Ɵ ene. Cree una función para resolver el problema... |
| 100 | Capítulo 9 | Crear un algoritmo para hallar el factorial de un número; el factorial es el producto de tod... |
| 101 | Capítulo 9 | Dados 5 números, obtener la suma. Cree una función para resolver el problema. Sumar(E:num[]:... |
| 102 | Capítulo 9 | Ordene 4 números usando el método de ordenación por intercambio (burbuja). Cree un procedimi... |

---

## Parte 2: Índice de Problemas Propuestos (1 al 80)

| # | Capítulo | Enunciado |
|---|---|---|
| 01 | Capítulo 2 | Suma y resta de dos números enteros |
| 02 | Capítulo 2 | Cantidad de números enteros incluidos entre dos enteros |
| 03 | Capítulo 2 | Descomponer milímetros en metros, decímetros, centímetros y milímetros |
| 04 | Capítulo 2 | Calcular c y d mediante fórmulas algebraicas |
| 05 | Capítulo 2 | Porcentaje de cuatro números enteros respecto a su suma |
| 06 | Capítulo 2 | Área y perímetro de un cuadrado |
| 07 | Capítulo 2 | Equivalente de horas en minutos y segundos |
| 08 | Capítulo 2 | Convertir grados Fahrenheit a Celsius y Kelvin |
| 09 | Capítulo 2 | Área y perímetro de un rectángulo |
| 10 | Capítulo 2 | Convertir grados sexagesimales a centesimales |
| 11 | Capítulo 3 | Determinar si una persona es mayor o menor de edad |
| 12 | Capítulo 3 | Devolver el número menor de dos números enteros |
| 13 | Capítulo 3 | Determinar si dos números son iguales o diferentes |
| 14 | Capítulo 3 | Doble si es positivo, triple si es negativo y cero si es neutro |
| 15 | Capítulo 3 | Ordenar tres números enteros en forma ascendente y descendente |
| 16 | Capítulo 3 | Promedio de las tres mejores notas de cuatro y condición de aprobación |
| 17 | Capítulo 3 | Calcular saldo actual según movimiento de retiro o depósito |
| 18 | Capítulo 3 | Comparar dos números enteros a y b |
| 19 | Capítulo 3 | Determinar si tres longitudes forman un triángulo |
| 20 | Capítulo 3 | Tipo de triángulo según sus lados |
| 21 | Capítulo 4 | Dado el número de un mes (1-12), devolver el mes en letras. |
| 22 | Capítulo 4 | Lea un número del 1 al 7 y devuelva el día de la semana, considere que 1 es Domingo. |
| 23 | Capítulo 4 | Dados los operadores aritméticos (+, -, * y /), devuelva el nombre del operador (Suma, Resta... |
| 24 | Capítulo 4 | Dado el número de un canal de televisión, determine cuál es el nombre del canal. |
| 25 | Capítulo 4 | Política de descuento al sueldo según Tipo de Tarjeta y Sexo. Calcular monto de descuento y ... |
| 26 | Capítulo 4 | Una frutería ofrece manzanas con descuento según kilos. Ingresar kilos y precio por kilo, de... |
| 27 | Capítulo 4 | Obtenga el nombre del estado civil según código: 0=Soltero, 1=Casado, 2=Divorciado, 3=Viudo. |
| 28 | Capítulo 4 | Determinar el monto por utilidades según tiempo de servicio y cargo. |
| 29 | Capítulo 4 | Obtener ciudad que visitará según sexo y puntaje. |
| 30 | Capítulo 4 | Dada una fecha (día, mes, año), determine cuántos días faltan para que acabe el año (conside... |
| 31 | Capítulo 5 | Obtener el factorial de un número (1 * 2 * ... * N) usando Mientras. |
| 32 | Capítulo 5 | Dado un rango de números enteros (a y b), obtener la cantidad de números pares e impares que... |
| 33 | Capítulo 5 | Calcular la suma y el producto de los N primeros números naturales múltiplos de 3 (3, 6, 9, ... |
| 34 | Capítulo 5 | Dado un número entero, determinar cuántos dígitos 0 contiene. |
| 35 | Capítulo 5 | Se requiere saber si existe un determinado dígito en un número dado. |
| 36 | Capítulo 5 | Dado un número entero, determinar cuál es el porcentaje de dígitos pares, impares y neutros ... |
| 37 | Capítulo 5 | Dado un rango de números (a y b), determine cuántos números primos contiene. |
| 38 | Capítulo 5 | Dado un rango de números (a y b), determine cuántos números capicúa hay. |
| 39 | Capítulo 5 | Dados 2 números, obtener el MCD (máximo común divisor) usando el método de Euclides (divisio... |
| 40 | Capítulo 5 | Dados 2 números, obtener el MCD (máximo común divisor) usando el método de factorización sim... |
| 41 | Capítulo 6 | Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N). |
| 42 | Capítulo 6 | Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primero... |
| 43 | Capítulo 6 | Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números p... |
| 44 | Capítulo 6 | Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con... |
| 45 | Capítulo 6 | Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para). |
| 46 | Capítulo 6 | Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del div... |
| 47 | Capítulo 6 | Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n). |
| 48 | Capítulo 6 | Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!). |
| 49 | Capítulo 6 | Obtenga la cantidad de los números primos de n cifras. |
| 50 | Capítulo 6 | Obtenga la cantidad de los números capicúas de n cifras. |
| 51 | Capítulo 7 | Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valore... |
| 52 | Capítulo 7 | Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor. |
| 53 | Capítulo 7 | Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha i... |
| 54 | Capítulo 7 | Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descend... |
| 55 | Capítulo 7 | Ingrese 6 números en un vector y determine cuántos números repetidos existen. |
| 56 | Capítulo 7 | Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila. |
| 57 | Capítulo 7 | Ingrese 6 números en una matriz de 3x2 y obtenga el promedio aritmético. |
| 58 | Capítulo 7 | En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la... |
| 59 | Capítulo 7 | Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matri... |
| 60 | Capítulo 7 | Cree una matriz de 4x3 y obtenga los números mayores de cada columna. |
| 61 | Capítulo 8 | Mensaje de bienvenida personalizado |
| 62 | Capítulo 8 | Invertir un nombre |
| 63 | Capítulo 8 | Reemplazar espacios en blanco por asteriscos |
| 64 | Capítulo 8 | Determinar si una letra está en minúscula o mayúscula |
| 65 | Capítulo 8 | Determinar si una palabra existe en una frase |
| 66 | Capítulo 8 | Determinar si una palabra es palíndromo |
| 67 | Capítulo 8 | Contar cuántas palabras palíndromos hay en una frase |
| 68 | Capítulo 8 | Determinar cuántas palabras se repiten en una frase |
| 69 | Capítulo 8 | Encriptar una frase sumando 2 posiciones ASCII |
| 70 | Capítulo 8 | Desencriptar una frase restando 2 posiciones ASCII |
| 71 | Capítulo 9 | Área y perímetro de un cuadrado usando un procedimiento |
| 72 | Capítulo 9 | Promedio de las dos notas mayores usando un procedimiento |
| 73 | Capítulo 9 | Etapa de la vida según la edad usando un procedimiento |
| 74 | Capítulo 9 | Suma de dígitos pares e impares de un número usando un procedimiento |
| 75 | Capítulo 9 | Clasificar un carácter usando un procedimiento |
| 76 | Capítulo 9 | Área de un rectángulo usando una función |
| 77 | Capítulo 9 | Descuento o recargo según tipo de cliente y forma de pago usando funciones |
| 78 | Capítulo 9 | Invertir un número entero usando una función |
| 79 | Capítulo 9 | Determinar si una palabra es palíndromo usando una función |
| 80 | Capítulo 9 | Multiplicación de dos matrices 2x2 usando una función |
