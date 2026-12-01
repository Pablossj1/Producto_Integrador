//! Propuesto 20: Tipo de triángulo según sus lados

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: f64 = read_line("Ingrese la longitud del lado a: ").parse().unwrap_or(0.0);
    let b: f64 = read_line("Ingrese la longitud del lado b: ").parse().unwrap_or(0.0);
    let c: f64 = read_line("Ingrese la longitud del lado c: ").parse().unwrap_or(0.0);
    let es_triangulo = a > 0.0 && b > 0.0 && c > 0.0
        && a > (b - c).abs() && a < b + c
        && b > (a - c).abs() && b < a + c
        && c > (a - b).abs() && c < a + b;
    if !es_triangulo {
        println!("Las longitudes NO forman un triángulo.");
    } else if a == b && b == c {
        println!("Triángulo Equilátero");
    } else if a == b || a == c || b == c {
        println!("Triángulo Isósceles");
    } else {
        println!("Triángulo Escaleno");
    }
}
