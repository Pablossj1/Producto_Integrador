//! Propuesto 45: Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para).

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
    let mut cantidad: i64 = 0;
    for i in a..=b {
        if i >= 0 {
            let mut temp = i;
            let mut inv = 0;
            while temp > 0 {
                inv = inv * 10 + (temp % 10);
                temp /= 10;
            }
            if inv == i {
                cantidad += 1;
            }
        }
    }
    println!("\nCantidad de numeros capicua: {}", cantidad);
}
