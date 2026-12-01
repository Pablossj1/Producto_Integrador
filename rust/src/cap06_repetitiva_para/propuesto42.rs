//! Propuesto 42: Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primeros números naturales.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i64 = read_line("Ingrese N: ").parse().unwrap_or(0);
    let mut suma: i64 = 0;
    let mut cantidad: i64 = 0;
    for i in 1..=n {
        if i % 3 == 0 && i % 5 == 0 {
            suma += i;
            cantidad += 1;
        }
    }
    println!("\nCantidad de divisibles por 3 y 5: {}", cantidad);
    println!("Suma de divisibles por 3 y 5: {}", suma);
}
