package boletin1;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		Scanner reader=new Scanner(System.in);
		
		int num[]=new int [8];
		
		boolean esPar=false;
		
		for(int i=0;i<num.length;i++) {
			System.out.println("Introduce un número:");
			num[i]=reader.nextInt();
		}
		
		for(int i=0;i<num.length;i++) {
			if(num[i] %2==0) {
				System.out.println("El número "+num[i]+" es par");
				}else{
				System.out.println("El número "+num[i]+" es impar");
				}
			
		}
		
		reader.close();
		}
	}



