//! Propuesto 8: Convertir grados Fahrenheit a Celsius y Kelvin

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let f: f64 = read_line("Ingrese la temperatura en grados Fahrenheit: ").parse().unwrap_or(0.0);
    let c = (f - 32.0) * 5.0 / 9.0;
    let k = c + 273.15;
    println!("Celsius: {:.2} °C", c);
    println!("Kelvin: {:.2} K", k);
}
