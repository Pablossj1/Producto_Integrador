//! Propuesto 74: Suma de dígitos pares e impares de un número usando un procedimiento

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn sumar_digitos(numero: i64, suma_pares: &mut i64, suma_impares: &mut i64) {
    let mut n = numero.abs();
    *suma_pares = 0;
    *suma_impares = 0;
    while n > 0 {
        let d = n % 10;
        if d % 2 == 0 {
            *suma_pares += d;
        } else {
            *suma_impares += d;
        }
        n /= 10;
    }
}

pub fn main() {
    let numero: i64 = read_line("Ingrese un número entero: ").parse().unwrap_or(0);
    let mut suma_pares = 0;
    let mut suma_impares = 0;
    sumar_digitos(numero, &mut suma_pares, &mut suma_impares);
    println!("Suma de dígitos pares: {}", suma_pares);
    println!("Suma de dígitos impares: {}", suma_impares);
}
