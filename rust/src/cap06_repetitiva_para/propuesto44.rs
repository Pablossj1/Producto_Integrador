//! Propuesto 44: Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con 0 y 1).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Ingrese N: ").parse().unwrap_or(0);
    let mut a: i64 = 0;
    let mut b: i64 = 1;
    let mut suma: i64 = 0;
    let mut cantidad: i64 = 0;
    print!("\nSerie:");
    while a < n {
        print!(" {}", a);
        suma += a;
        cantidad += 1;
        let siguiente = a + b;
        a = b;
        b = siguiente;
    }
    println!("\nCantidad: {}", cantidad);
    println!("Suma: {}", suma);
}
