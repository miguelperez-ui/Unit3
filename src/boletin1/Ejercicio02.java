package boletin1;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {

		Scanner reader=new Scanner(System.in);
		
		double numeros[]= new double[5];
		
		for(int i=0;i < numeros.length;i++) {
			System.out.println("Introduce un número decimal: ");
			numeros[i]=reader.nextDouble();
		}
		
		System.out.println(Arrays.toString(numeros));
		
		reader.close();
	}

}
