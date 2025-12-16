package boletin1;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		Scanner reader= new Scanner(System.in);
		
		int numeros[]= new int[10];
		
		for(int i=0;i<10;i++) {
			System.out.println("Introduce un número: ");
			numeros[i]= reader.nextInt();
		}
		
		for(int i=numeros.length-1;i>=0;i--) {
			System.out.print(numeros[i]+ " ");
		}
		
		reader.close();

	}

}
