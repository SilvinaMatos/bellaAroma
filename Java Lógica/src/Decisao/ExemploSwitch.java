package Decisao;

import java.util.Scanner;

public class ExemploSwitch {

	public static void main(String[] args) {
		int n1,n2,op;
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o primeiro numero: ");
		n1=ler.nextInt();
		System.out.println("Digite o segundo numero: ");
		n2=ler.nextInt();
		System.out.println("Escolha uma das opções abaixo: ");
		System.out.print("\n1-soma \n2-subtracao \n3-divisao \n4-multiplicacao: ");
		op=ler.nextInt();
		switch(op) {
		case 1:
			System.out.println("A soma e:"+(n1+n2));
			break;
		case 2:
			System.out.println("A subtração e: "+(n1-n2));
			break;
		case 3:
			if(n2!=0)
				System.out.println("A divisão é: "+n1/n2);
			else
				System.out.println("Erro!!! Divisão por zero");
			break;
		default:
			System.out.println("Opção invalida!!!!");
			
		}

	}

}
