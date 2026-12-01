//! Propuesto 53: Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha ingresado.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut v = [0i32; 6];
    for i in 0..6 {
        v[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let n: i32 = read_line("Ingrese el divisor (n): ").parse().unwrap_or(0);
    let mut cantidad = 0;
    if n != 0 {
        for &num in &v {
            if num % n == 0 {
                cantidad += 1;
            }
        }
    }
    println!("\nCantidad de multiplos de {}: {}", n, cantidad);
}
