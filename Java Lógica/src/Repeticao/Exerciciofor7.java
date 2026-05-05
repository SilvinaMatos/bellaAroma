package Repeticao;
//fibonnacci
import java.util.Scanner;

public class Exerciciofor7 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int proximo=0,anterior=0,atual=1,limite;
		System.out.println("Quantos elemento fibonnnacci deseja gerar: ");
		limite=ler.nextInt();
		System.out.print(atual);
		for (int n=1;n<limite;n++)
		{
			proximo=anterior+atual;
			System.out.println(proximo+" ");
			anterior=atual;
			atual=proximo;
		}

	}

}
