package Decisao;

import java.util.Scanner;



public class Exercicio5 {

	public static void main(String[] args) {
		Scanner ler= new Scanner(System.in);
		int peso;
		double alt,imc;
		System.out.println("Digite seu peso ");
		peso=ler.nextInt();
		System.out.println("Digite a sua altura ");
		alt=ler.nextDouble();
		imc=peso/(alt*alt);
		System.out.println("Seu IMC é de:   "+imc);
		if(imc<17)
			System.out.println("Muito abaixo do peso");
		else if(imc>=17 && imc<18.5)
			System.out.println("Abaixo do peso");
		else if(imc>=18.5 &&imc<25)
			System.out.println("Parabéns, peso ideal");
		else if()
			
		
		
		
	}

}
