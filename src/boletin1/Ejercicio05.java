package boletin1;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);

		// Nuevo array para almacenar valores
		double num[] = new double[10];

		// Variable para almacenar la suma de todos los números
		double suma = 0;

		// Para almacenar los valores
		for (int i = 0; i < 10; i++) {
			System.out.println("Introduce un número real:");
			num[i] = reader.nextDouble();
		}

		// Para sumar los valores
		for (int i = 0; i < 10; i++) {
			suma += num[i];
		}

		// Variable para almacenar el número menor
		double mayor = num[0];

		// Para saber el número mayor
		for (int i = 0; i < num.length; i++) {
			if (num[i] > mayor) {
				mayor = num[i];
			}
		}

		// Variable para almacenar el número menor
		double menor = num[0];

		// Para saber cual es el menor
		for (int i = 0; i < num.length; i++) {
			if (num[i] < menor) {
				menor = num[i];
			}
		}

		// Mensaje final
		System.out.println("La suma es: " + suma);

		System.out.println("El número mayor es: " + mayor);

		System.out.println("El número menor es: " + menor);

		// cerrar scanner
		reader.close();

	}

}
