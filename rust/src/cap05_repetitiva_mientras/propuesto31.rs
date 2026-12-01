//! Propuesto 31: Obtener el factorial de un número (1 * 2 * ... * N) usando Mientras.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Numero N: ").parse().unwrap_or(0);
    if n < 0 {
        println!("\nEl factorial no esta definido para numeros negativos.");
    } else {
        let mut fact: u64 = 1;
        let mut i: u64 = 1;
        while i <= n as u64 {
            fact *= i;
            i += 1;
        }
        println!("\nFactorial de {}: {}", n, fact);
    }
}
