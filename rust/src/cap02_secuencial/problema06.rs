//! Problema 6: Dado un número de 5 dígitos, devolver el número en orden inverso.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut r = n % 10;
    n /= 10;
    let mut ni = r * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    r = n % 10;
    n /= 10;
    ni = (ni + r) * 10;

    ni += n;
    println!("\nInverso: {}", ni);
}
