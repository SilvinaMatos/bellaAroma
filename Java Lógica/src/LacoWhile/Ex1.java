package LacoWhile;

import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double n1,n2;
		int op;
				
		System.out.println("Digite -1 para usar a calculadora");
		int resp=ler.nextInt();
		
		while(resp==-1) {
		
		System.out.println("Digite o primeiro numero: ");
		n1=ler.nextInt();
				
		System.out.println("Digite o segundo numero: ");
		n2=ler.nextInt();
		
		System.out.println("Escolha uma opção de calculo");
		System.out.println("\n1-soma\n2-subtração\n3-multiplicação\n4-multiplicação: ");
		op=ler.nextInt();
		switch(op)
		{
		case 1:
			System.out.println("A soma dos valores é: "+(n1+n2));
			break;
			
		case 2:
			System.out.println("A subtração dos valores é: "+(n1-n2));
			break;
			
		case 3:
			if(n2==0)
				System.out.println("Erro divisão por zero");
			else
				System.out.println("A divisão dos valores é: "+n1/n2);
			break;
		
		case 4:
			System.out.println("A multiplicação é:"+n1*n2);
			break;
		default:
			System.out.println("Opção inválida");
			
			
		}
		
		System.out.print("\nDigite -1 para fazer outro calculo: ");
		resp=ler.nextInt();
		}
		System.out.println("Fim do programa!!!");
	}
			
		

	}


