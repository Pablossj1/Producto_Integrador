//! Propuesto 58: En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la suma de la matriz resultante.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut m = [[0.0f64; 3]; 2];
    for i in 0..2 {
        for j in 0..3 {
            m[i][j] = read_line(&format!("Matriz[{}][{}]: ", i, j))
                .parse()
                .unwrap_or(0.0);
        }
    }
    let k: f64 = read_line("Valor K: ").parse().unwrap_or(0.0);
    let mut suma = 0.0;
    println!("\nMatriz resultante:");
    for i in 0..2 {
        for j in 0..3 {
            m[i][j] *= k;
            suma += m[i][j];
            print!("{:8.2} ", m[i][j]);
        }
        println!();
    }
    println!("\nSuma de la matriz resultante: {:.2}", suma);
}
