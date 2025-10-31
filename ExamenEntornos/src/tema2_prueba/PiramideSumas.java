package tema2_prueba;

import java.util.Scanner;

public class PiramideSumas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String resp; // AND20251101 - Variable declarada fuera del bucle para poder usarla después.

		do {
			int numero = leerEntero(sc, "Introduzca un número: ");
			// AND20251101 - Faltaba punto y coma (;) al final de la instrucción

			while (numero < 0 || numero > 20) {
				// AND20251101 - El operador lógico era incorrecto (&& en vez de ||), hacía que nunca entrara en el bucle
				numero = leerEntero(sc, "**Valor fuera de rango** Introduzca un número entre 0 y 20: ");
			}

			System.out.println("\nSu pirámide de sumas es la siguiente:\n" + piramide(numero));

			System.out.print("¿Quiere hacer otra pirámide? (s/n) ");
			resp = sc.next().trim().toUpperCase();
			// AND20251101 - Se había redeclarado la variable "resp" dentro del bucle y daba error.

		} while (resp.equals("S"));
		// AND20251101 - Faltaba cerrar el paréntesis del while.

		borrarConsola();
		System.out.println("¡¡¡PROGRAMA FINALIZADO!!!");

		sc.close();
	}

	private static int leerEntero(Scanner sc, String mensaje) {
		System.out.print(mensaje);
		while (!sc.hasNextInt()) {
			System.out.print("**Valor no válido** Introduzca un número entero: ");
			sc.next();
		}
		return sc.nextInt();
	}

	public static void borrarConsola() {
		for (int i = 0; i < 50; i++) {
			// AND20251101 - Habia una coma y se debia usar punto y coma, en el bucle for.
			System.out.println();
		}
	}

	public static String piramide(int num) {
		String res = "";
		int n = num;

		while (n >= 0) {
			// AND20251101 - La condición esta al reves, el bucle deberia ir desde n hasta 0, y no al revés.
			int cont = 0;
			int total = 0;
			res += n + " => 0 ";

			while (cont <= n) {
				// AND20251101 - Faltaban llaves y el código dentro del bucle no se ejecutaba bien.
				if (cont > 0)
					res += "+ " + cont + " ";
				total += cont;
				cont += 1;
			}

			if (n != 0) {
				res += "= " + total;
			}

			res += "\n";
			n -= 1;
		}

		return res;
		// AND20251101 - La variable devuelta estaba mal escrita ("resultado" no existía).
	}

}