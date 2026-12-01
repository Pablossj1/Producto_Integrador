//! Problema 55: Dado un número entero en base 10, convertir el número a otra base menor que 10 (Mientras).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n: i32 = read_line("Numero Base 10: ").parse().unwrap_or(0);
    let b: i32 = read_line("Convertir a base: ").parse().unwrap_or(2);
    let mut i = 0;
    let mut r = 0;
    while n > 0 {
        let d = n % b;
        n /= b;
        i = i * 10 + d;
    }
    while i > 0 {
        let d = i % 10;
        i /= 10;
        r = r * 10 + d;
    }
    println!("\nResultado: {}", r);
}
