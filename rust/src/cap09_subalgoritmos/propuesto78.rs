//! Propuesto 78: Invertir un número entero usando una función

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn invertir_numero(numero: i64) -> i64 {
    let signo = if numero < 0 { -1 } else { 1 };
    let mut n = numero.abs();
    let mut invertido = 0;
    while n > 0 {
        invertido = invertido * 10 + (n % 10);
        n /= 10;
    }
    signo * invertido
}

pub fn main() {
    let numero: i64 = read_line("Ingrese un número entero: ").parse().unwrap_or(0);
    println!("Número invertido: {}", invertir_numero(numero));
}
