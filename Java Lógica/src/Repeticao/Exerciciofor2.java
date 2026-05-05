package Repeticao;

import java.util.Scanner;

public class Exerciciofor2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int tab;
		System.out.print("Escolha uma tabuada: ");
		tab=ler.nextInt();
		for(int n=1;n<=10;n++)
		System.out.println(tab+"x" +n+ "="+tab*n);
	

	}

}
