//! Propuesto 41: Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N).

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
    let mut suma_cuadrados: i64 = 0;
    let mut suma_cubos: i64 = 0;
    for i in 1..=n {
        suma_cuadrados += i * i;
        suma_cubos += i * i * i;
    }
    println!("\nSuma de cuadrados: {}", suma_cuadrados);
    println!("Suma de cubos: {}", suma_cubos);
}
