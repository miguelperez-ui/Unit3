package boletin3;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		Scanner reader= new Scanner(System.in);
		
		
		boolean esMenor;
		boolean esMayor;
		
		double notas[][];
		notas= new double[6][17];
		
		//Para preguntar las notas de cada alummno
		for(int i=1; i<=4;i++) {
			System.out.println("Introduzca sus notas, Alumno "+i);
			for(int j=1;j<=5;j++) {
				System.out.println("Asignatura numero "+j+":");
				notas[i][j]=reader.nextDouble();
			}
		}
		
		for(int i=0;i<4;i++) {
			for(int j=1;j<=5;j++) {
				
			}
		}
		
		reader.close();
	}

}
