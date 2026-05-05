package Matriz;

import java.util.Scanner;

public class ExercicioMatriz03 {

	public static void main(String[] args) {
		int matriz[][] = new int [3][10];
		Scanner sc = new Scanner (System.in);
		int anterior = 0, atual = 1, proximo=0;
		for(int i=0;i<10;i++)
		{
			matriz[0][i]=anterior;
			proximo=anterior+atual;
			anterior=atual;
			atual=proximo;
		}
		System.out.println("Digite o valor da inicial da PA ");
		int inicioPA=sc.nextInt();
		System.out.println("Digite a razão da PA: ");
		int razaoPA=sc.nextInt();
		for(int i=0;i<10;i++)
		{
			matriz[1][i]=inicioPA;
			inicioPA+=razaoPA;
		}
		System.out.println("Digite o valor da inicial da PG ");
		int inicioPG=sc.nextInt();
		System.out.println("Digite a razão da PG: ");
		int razaoPG=sc.nextInt();
		for(int i=0;i<10;i++)
		{
			matriz[1][i]=inicioPG;
			inicioPG+=razaoPG;
	}
System.out.println("Imprimindo a matriz");
		for(int i=0i<10;i++)
	
		}
	}

