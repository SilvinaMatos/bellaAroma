package ExerciciosLogica;

import java.util.Scanner;

public class ExercicioLogica07 {
	//Faça um algoritmo onde o usuário possa escolher dentre os seguintes programas:
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Qual programa você que escolher:");
		System.out.println("\\t 1 para saber altura\\t 2 Peso\\t 3 Qual o maior numero\\t 4 Dia da semana");
		int op=ler.nextInt();
		switch(op) {
//a-) Altura A e B e o programa diga quem é maior ou menor ou se é igual		
		case 1:
		double AlturaA, AlturaB;
		System.out.print("Digite a altura da primeira pessoa: ");
		AlturaA=ler.nextDouble();
		System.out.print("Digite a altura da segunda pessoa: ");
		AlturaB=ler.nextDouble();
		if (AlturaA>AlturaB) {
		System.out.print("A primeira pessoa é mais alta que a segunda");
		}
			else if (AlturaA<AlturaB) {
			System.out.print("A segunda pessoa é mais alta que a primeira");
			}	
			else {
			System.out.print("As duas pessoas tem a mesma altura");
		}
		break;
//b) Peso A e B o programa diga quem é mais pesado ou se tem o mesmo peso
		case 2:
			int PesoA, PesoB;
			System.out.print("Digite o peso da primeira pessoa: ");
			PesoA=ler.nextInt();
			System.out.print("Digite o peso da segunda pessoa: ");
			PesoB=ler.nextInt();
			if (PesoA>PesoB) {
			System.out.print("A primeira pessoa é mais pesada que a segunda");
			}
				else if (PesoA<PesoB) {
				System.out.print("A segunda pessoa é mais pesada que a primeira");
				}	
				else {
				System.out.print("As duas pessoas tem a mesmo Peso");
				}	
			break;
			//c) Arrumar a ordem crescente e decrescente dos numeros sendo x o menor, y intermediario e z o maior
		case 3:
		int a, x, b, y, c, z;
		System.out.println("Digite o primeiro numero");
		a=ler.nextInt();
		System.out.println("Digite o segundo numero");
		b=ler.nextInt();
		System.out.println("Digite o terceiro numero");
		c=ler.nextInt();
		
		if (a<=b && a<=c) {
			x=a;
			System.out.println("x (menor): " + x);
			if (b<=c) {
				y=b;
				z=c;}
			else {
				y=c;
				z=b;
				System.out.println("y (medio): " + y);
				}}
			else if (b<=a && b<=c) {	
				x=b;
				if (a<=c) {
					y=a;
					z=b;
					System.out.println("z (maior): " + z);}
				else {
					y=b;
					z=a;
				}}
		break;
//d) ler os dias da semana
		
	case 4:
	int dia;
	
	System.out.println("Digite de 1 a 7 para saber o dia da semana correspondente: ");
	dia=ler.nextInt();
		switch(dia) {
		case 1:
			System.out.println("Domingo");
			break;
		case 2:
			System.out.println("Segunda-feira");
			break;
		case 3:
			System.out.println("Terça-feira");
			break;
		case 4:
			System.out.println("Quarta-feira");
			break;
		case 5:
			System.out.println("Quinta-feira");
			break;
		case 6:
			System.out.println("Sexta-fera");
			break;
		case 7:
			System.out.println("Sábado");
			break;
			default:
				System.out.println("Número inválido");
		}
		} 
		}    }
