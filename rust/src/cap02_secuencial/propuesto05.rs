//! Propuesto 5: Porcentaje de cuatro números enteros respecto a su suma

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n1: i64 = read_line("Ingrese el primer número entero: ").parse().unwrap_or(0);
    let n2: i64 = read_line("Ingrese el segundo número entero: ").parse().unwrap_or(0);
    let n3: i64 = read_line("Ingrese el tercer número entero: ").parse().unwrap_or(0);
    let n4: i64 = read_line("Ingrese el cuarto número entero: ").parse().unwrap_or(0);
    let suma = n1 + n2 + n3 + n4;
    if suma == 0 {
        println!("Error: La suma de los 4 números es 0, no se puede calcular el porcentaje.");
        return;
    }
    let s = suma as f64;
    println!("Suma total: {}", suma);
    println!("Porcentaje 1: {:.2}%", (n1 as f64) * 100.0 / s);
    println!("Porcentaje 2: {:.2}%", (n2 as f64) * 100.0 / s);
    println!("Porcentaje 3: {:.2}%", (n3 as f64) * 100.0 / s);
    println!("Porcentaje 4: {:.2}%", (n4 as f64) * 100.0 / s);
}
