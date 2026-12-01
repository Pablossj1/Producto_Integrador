//! Propuesto 32: Dado un rango de números enteros (a y b), obtener la cantidad de números pares e impares que contiene el rango, sin considerar los múltiplos de 5.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a: i32 = read_line("Inicio del rango (a): ").parse().unwrap_or(0);
    let mut b: i32 = read_line("Fin del rango (b): ").parse().unwrap_or(0);
    if a > b {
        std::mem::swap(&mut a, &mut b);
    }

    let mut pares = 0;
    let mut impares = 0;
    let mut i = a;
    while i <= b {
        if i % 5 != 0 {
            if i % 2 == 0 {
                pares += 1;
            } else {
                impares += 1;
            }
        }
        i += 1;
    }

    println!("\nCantidad de pares (sin multiplos de 5): {}", pares);
    println!("Cantidad de impares (sin multiplos de 5): {}", impares);
}
