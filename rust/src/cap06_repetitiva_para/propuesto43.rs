//! Propuesto 43: Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números pares, impares y múltiplos de 3.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a: i64 = read_line("Ingrese inicio del rango (a): ").parse().unwrap_or(0);
    let mut b: i64 = read_line("Ingrese fin del rango (b): ").parse().unwrap_or(0);
    if a > b {
        std::mem::swap(&mut a, &mut b);
    }
    let (mut suma_pares, mut cant_pares) = (0i64, 0i64);
    let (mut suma_impares, mut cant_impares) = (0i64, 0i64);
    let (mut suma_mult3, mut cant_mult3) = (0i64, 0i64);
    for i in a..=b {
        if i % 2 == 0 {
            suma_pares += i;
            cant_pares += 1;
        } else {
            suma_impares += i;
            cant_impares += 1;
        }
        if i % 3 == 0 {
            suma_mult3 += i;
            cant_mult3 += 1;
        }
    }
    println!("\nPares       -> Cantidad: {}, Suma: {}", cant_pares, suma_pares);
    println!("Impares     -> Cantidad: {}, Suma: {}", cant_impares, suma_impares);
    println!("Multiplos 3 -> Cantidad: {}, Suma: {}", cant_mult3, suma_mult3);
}
