package Introducao;

import java.util.Scanner;

public class Variaveis {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int idade, peso;
		double altura;
		System.out.print("Digite sua idade:  ");
		idade=ler.nextInt();
		System.out.print("Digite seu peso:  ");
		peso=ler.nextInt();
		System.out.print("Digite sua altura:  ");
		altura=ler.nextDouble();
		System.out.println("Você tem "+idade+ "anos");
		idade=ler.nextInt();		
		System.out.println("sua altura e "+altura+" e seu peso e "+ peso);
		
	
	}

}
