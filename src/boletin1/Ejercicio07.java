package boletin1;

import java.util.Scanner;

public class Ejercicio07 {

	public static void main(String[] args) {
		try (Scanner reader = new Scanner(System.in)) {
			String meses[]= {"Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"};
			
			double temperaturas[]=new double[meses.length];
			
			int posicion;
			
			int numeroAsteriscos=0;
			
			int posicionAsteriscos;
			
			System.out.println("Introduce la temperatura media de cada mes del año: ");
			System.out.println("----------------------------------------------------");
			
			
			for(posicion=0;posicion<meses.length;posicion++) {
				System.out.println("Temperatura media de " +meses[posicion] + " : ");
				temperaturas[posicion]= reader.nextDouble();
			}
			for(posicion=0;posicion<meses.length;posicion++) {
				System.out.print(meses[posicion] + ":");
				numeroAsteriscos= (int) temperaturas[posicion];
				for(posicionAsteriscos=0;posicionAsteriscos<numeroAsteriscos;posicionAsteriscos++) {
					System.out.print("*");
			}
				System.out.println();
			}
			
			
			reader.close();
		}

	}

}
