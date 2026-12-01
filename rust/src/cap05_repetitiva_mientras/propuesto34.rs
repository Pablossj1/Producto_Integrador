//! Propuesto 34: Dado un número entero, determinar cuántos dígitos 0 contiene.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Numero entero: ").parse().unwrap_or(0);
    let mut temp = n.abs();
    let mut ceros = 0;
    if temp == 0 {
        ceros = 1;
    } else {
        while temp > 0 {
            if temp % 10 == 0 {
                ceros += 1;
            }
            temp /= 10;
        }
    }
    println!("\nCantidad de digitos 0: {}", ceros);
}
