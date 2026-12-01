//! Propuesto 36: Dado un número entero, determinar cuál es el porcentaje de dígitos pares, impares y neutros (0).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Numero entero: ").parse().unwrap_or(0);
    let mut temp = n.abs();
    let mut pares = 0;
    let mut impares = 0;
    let mut neutros = 0;

    if temp == 0 {
        neutros = 1;
    } else {
        while temp > 0 {
            let dig = temp % 10;
            if dig == 0 {
                neutros += 1;
            } else if dig % 2 == 0 {
                pares += 1;
            } else {
                impares += 1;
            }
            temp /= 10;
        }
    }

    let total = (pares + impares + neutros) as f64;
    println!("\nPorcentaje de digitos pares: {:.2}%", pares as f64 * 100.0 / total);
    println!("Porcentaje de digitos impares: {:.2}%", impares as f64 * 100.0 / total);
    println!("Porcentaje de digitos neutros (0): {:.2}%", neutros as f64 * 100.0 / total);
}
