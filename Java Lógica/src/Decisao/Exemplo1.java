package Decisao;

import java.util.Scanner;

public class Exemplo1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int nota;
		System.out.print("Digite a nota do aluno: ");
		nota=ler.nextInt();
		if (nota>=7)
			System.out.println("Aprovado");
		else if(nota>=5 && nota<7)
			System.out.println("Reprovado");
		System.out.println("Fim do programa");
	}

}
