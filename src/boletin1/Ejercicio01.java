package boletin1;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		Scanner reader=new Scanner(System.in);
		
		int numeros[]=new int[100];
		
		for(int i=0;i<numeros.length;i++) {
			numeros[i]= (int) (Math.random()*10)+1;
			System.out.println(i+ numeros[i]+"");
		}
		
		reader.close();
	}

}
