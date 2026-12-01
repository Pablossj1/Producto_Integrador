//! Propuesto 51: Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valores almacenados.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut v = [0.0f64; 4];
    let mut suma = 0.0;
    for i in 0..4 {
        v[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0.0);
        suma += v[i];
    }
    let promedio = suma / 4.0;
    println!("\nSuma: {:.2}", suma);
    println!("Promedio: {:.2}", promedio);
}
