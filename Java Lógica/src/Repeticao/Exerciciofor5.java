package Repeticao;

import java.util.Scanner;

public class Exerciciofor5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int ini, fim, raz;
		System.out.println("Digite o valor do inicio: ");
		ini=ler.nextInt();
		System.out.println("\nDigite o valor de finalização: ");
		fim=ler.nextInt();
		System.out.println("\nDigite a razão: ");
		raz=ler.nextInt();
		for(int x=ini;x<=fim;x+=raz)
			System.out.println(x+" ");
		

	}

}
