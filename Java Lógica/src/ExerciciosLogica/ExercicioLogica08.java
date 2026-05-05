package ExerciciosLogica;

import java.util.Scanner;

public class ExercicioLogica08 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		System.out.println("Escolha uma numero para temperatura pode ser em Fahrenheit, Celsius ou Kelvin: ");
		double temp=ler.nextDouble();
		
		System.out.println("\n1-Fahrenheit para Celsius\n2-Celsius para fahrenheit\n3-Celsius para kelvin\n4-Kelvin, para Celsius\n5-Fahrenheit, para kelvin\n6-Kelvin para fahrenheit");
		int op=ler.nextInt();
		switch(op) {
		case 1:
			System.out.println("Conversão de Fahrenheit para Celsius é: "+((temp - 32) / 1.8));
			break;
		case 2:
			System.out.println("Conversão de Celsius para fahrenheit é: "+(temp * 1.8 + 32));
		break;
		case 3:
			System.out.println("Conversão de Celsius para Kelvin é: "+(temp + 273.15));
		break;
		case 4:
			System.out.println("Conversão de kelvin para Celsius é: "+(temp - 273.15));
		break;
		case 5:
			System.out.println("Conversão de Fahrenheit para kelvin é: "+((temp - 32) / 1.8 + 273.15));
		break;
		case 6:
			System.out.println("Conversãom de Kelvin para fahrenheit é: "+((temp - 273.15) * 1.8 + 32));
		break;
		default:
			System.out.println("Opção inválida");
		}
		}
		}
