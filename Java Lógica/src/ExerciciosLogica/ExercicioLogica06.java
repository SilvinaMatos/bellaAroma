package ExerciciosLogica;

import java.util.Scanner;

public class ExercicioLogica06 {
//Faça um programa onde o usuário digite dois números inteiros e o usuário possa escolher
//qual calculo ele que fazer (soma, subtração, divisão, multiplicação ou potencial de 2)	
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	double n1, n2;
	int op;
	System.out.println("Digite 1 para usar a calculadora: ");
	int resp=ler.nextInt();
	while(resp==1) {
		System.out.println("Digite o Primeiro numero: ");
		n1=ler.nextDouble();
		System.out.println("Digite o Segundo numero: ");
		n2=ler.nextDouble();
		System.out.println("Escolha uma opção de calculo: ");
	System.out.println("\\t1-soma\\t2-subtração\\t3-multiplicação\\t4-divisão\\t5potencial de 2: \"");
	op=ler.nextInt();
	switch(op) {
	case 1:
		System.out.println("A soma dos valores é: "+(n1+n2));
		break;
	case 2:
		System.out.println("A Subtração dos valores é: "+(n1-n2));
		break;
	case 3:
		System.out.println("A multiplicação dos valores é: "+(n1*n2));
		break;
	case 4:
		if(n2==0)
		System.out.println("Erro divisão por 0");
		else
		System.out.println("A divisão dos valores é: "+(n1*n2));
	case 5:
		System.out.println("Digite 1 para o potencial do primeiro numero ou 2 para o potencial do segundo numero");
		if(n1==1)
		System.out.println("O potencial de 2 é: "+(n1*n1));
		else
			System.out.println("O potencial de 2 é: "+(n2*n2));
		
	}
	}
	}
}
