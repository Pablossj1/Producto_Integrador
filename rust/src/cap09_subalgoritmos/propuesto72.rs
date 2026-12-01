//! Propuesto 72: Promedio de las dos notas mayores usando un procedimiento

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn promedio(n1: f64, n2: f64, n3: f64, prom: &mut f64) {
    let menor = n1.min(n2).min(n3);
    *prom = (n1 + n2 + n3 - menor) / 2.0;
}

pub fn main() {
    let n1: f64 = read_line("Ingrese la nota 1: ").parse().unwrap_or(0.0);
    let n2: f64 = read_line("Ingrese la nota 2: ").parse().unwrap_or(0.0);
    let n3: f64 = read_line("Ingrese la nota 3: ").parse().unwrap_or(0.0);
    let mut prom = 0.0;
    promedio(n1, n2, n3, &mut prom);
    println!("Promedio de las dos notas mayores: {:.2}", prom);
}
