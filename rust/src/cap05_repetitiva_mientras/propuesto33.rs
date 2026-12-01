//! Propuesto 33: Calcular la suma y el producto de los N primeros números naturales múltiplos de 3 (3, 6, 9, ..., 3*N).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Cantidad N de multiplos de 3: ").parse().unwrap_or(0);
    let mut suma: i64 = 0;
    let mut producto: i64 = if n > 0 { 1 } else { 0 };
    let mut i: i64 = 1;
    while i <= n {
        let mult = 3 * i;
        suma += mult;
        producto *= mult;
        i += 1;
    }
    println!("\nSuma: {}", suma);
    println!("Producto: {}", producto);
}
