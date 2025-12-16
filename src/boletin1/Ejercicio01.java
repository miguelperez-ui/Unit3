package boletin1;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		Scanner reader=new Scanner(System.in);
		
		int numeros[]=new int[10];
		
		for(int i=0;i<numeros.length;i++) {
			numeros[i]= (int) (Math.random()*100)+1;
			
		}
		
		System.out.println(Arrays.toString(numeros));
		
		reader.close();
	}

}
