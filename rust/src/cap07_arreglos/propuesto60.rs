//! Propuesto 60: Cree una matriz de 4x3 y obtenga los números mayores de cada columna.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut m = [[0.0f64; 3]; 4];
    for i in 0..4 {
        for j in 0..3 {
            m[i][j] = read_line(&format!("Matriz[{}][{}]: ", i, j))
                .parse()
                .unwrap_or(0.0);
        }
    }
    println!();
    for j in 0..3 {
        let mut mayor = m[0][j];
        for i in 1..4 {
            if m[i][j] > mayor {
                mayor = m[i][j];
            }
        }
        println!("Mayor de columna {}: {}", j + 1, mayor);
    }
}
