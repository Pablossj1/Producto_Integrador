//! Propuesto 16: Promedio de las tres mejores notas de cuatro y condición de aprobación

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n1: f64 = read_line("Ingrese la nota 1: ").parse().unwrap_or(0.0);
    let n2: f64 = read_line("Ingrese la nota 2: ").parse().unwrap_or(0.0);
    let n3: f64 = read_line("Ingrese la nota 3: ").parse().unwrap_or(0.0);
    let n4: f64 = read_line("Ingrese la nota 4: ").parse().unwrap_or(0.0);
    let mut menor = n1;
    if n2 < menor { menor = n2; }
    if n3 < menor { menor = n3; }
    if n4 < menor { menor = n4; }
    let promedio = (n1 + n2 + n3 + n4 - menor) / 3.0;
    println!("Promedio de las 3 mejores notas: {:.2}", promedio);
    if promedio >= 11.0 {
        println!("Aprobado");
    } else {
        println!("Desaprobado");
    }
}
