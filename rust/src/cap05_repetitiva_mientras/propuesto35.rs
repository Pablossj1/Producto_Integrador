//! Propuesto 35: Se requiere saber si existe un determinado dígito en un número dado.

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
    let d: i64 = read_line("Digito a buscar (0-9): ").parse().unwrap_or(-1);

    let mut temp = n.abs();
    let mut existe = false;
    if temp == 0 {
        existe = d == 0;
    } else {
        while temp > 0 && !existe {
            if temp % 10 == d {
                existe = true;
            }
            temp /= 10;
        }
    }

    if existe {
        println!("\nEl digito {} SI existe en el numero {}.", d, n);
    } else {
        println!("\nEl digito {} NO existe en el numero {}.", d, n);
    }
}
