//! Propuesto 14: Doble si es positivo, triple si es negativo y cero si es neutro

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Ingrese un número entero: ").parse().unwrap_or(0);
    let resultado = if n > 0 {
        n * 2
    } else if n < 0 {
        n * 3
    } else {
        0
    };
    println!("Resultado: {}", resultado);
}
