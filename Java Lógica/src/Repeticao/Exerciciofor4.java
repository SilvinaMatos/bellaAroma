package Repeticao;

import java.util.Scanner;

public class Exerciciofor4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int num, fat=1;
		System.out.print("Escolha um numero para o fatorial: ");
		num=ler.nextInt();
		for(int x=num;x>1;x--)
			fat*=x;
		System.out.println("O fatorial de "+num+" e "+fat);
		
		
	}

}
