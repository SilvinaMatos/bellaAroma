package Decisao;

import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numeroPar;
		float numeroImpar;
		System.out.println("Digite um numero:  ");
		numeroPar=ler.nextInt();
		if(numeroPar% 2 ==0)
			System.out.println("Numero Par");
		else
			System.out.println("Numero Impar");
		
		
	}

}
