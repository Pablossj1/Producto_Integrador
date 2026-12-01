//! Propuesto 56: Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut m = [[0.0f64; 2]; 3];
    for i in 0..3 {
        for j in 0..2 {
            m[i][j] = read_line(&format!("Matriz[{}][{}]: ", i, j))
                .parse()
                .unwrap_or(0.0);
        }
    }
    println!();
    for i in 0..3 {
        let mut suma_fila = 0.0;
        for j in 0..2 {
            suma_fila += m[i][j];
        }
        println!("Suma fila {}: {:.2}", i + 1, suma_fila);
    }
}
