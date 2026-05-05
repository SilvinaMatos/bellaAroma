package ExerciciosLogica;

import java.util.Scanner;

public class ExercicioLogica05 {
//Faça um programa onde o usuario digite um numero e o programa mostre se o 
	//numero é par ou impar
	public static void main(String[] args) {
		Scanner ler =new Scanner(System.in);
		int numPar;
		float numImp;
		System.out.println("Digite um numero: ");
		numPar=ler.nextInt();
		if(numPar% 2 ==0)//se o numero dividir por 2 e for =0 é par
		System.out.println("Numero Par");
			else
			System.out.println("Numero Impar");// se não ele é impar

	}

}
