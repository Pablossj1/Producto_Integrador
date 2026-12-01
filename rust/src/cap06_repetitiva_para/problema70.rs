//! Problema 70: Dado un número y un divisor, determine cuál es el número múltiplo antecesor al número ingresado.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let d: i32 = read_line("Divisor: ").parse().unwrap_or(1);
    let mut r = 0;
    for i in (1..n).rev() {
        if i % d == 0 {
            r = i;
            break;
        }
    }
    println!("\nRespuesta: {}", r);
}
