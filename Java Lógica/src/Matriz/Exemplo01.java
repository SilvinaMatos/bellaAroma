package Matriz;
import java.util.Scanner;
public class Exemplo01 {
	public static void main(String[] args) {
		int [][] mat = new int [3][3];
		int soma=0, linha, coluna;
		Scanner ler = new Scanner (System.in);
		for(linha=0;linha<3;linha++) //preenche a linha primeiro
		{
			for(coluna=0;coluna<3;coluna++) //preenche a coluna depois
			{
				System.out.println("Digite o valor para a linha "+linha+" e coluna "+coluna);
				mat[linha][coluna]=ler.nextInt();
				soma+=mat[linha][coluna];
			}
		}
		for(linha=0;linha<3;linha++)
		{
			for(coluna=0;coluna<3;coluna++)
			{
				System.out.print(mat[linha][coluna]+"\t");
			}
			System.out.println();	
		}
		System.out.println("A soma dos valores da matriz é: "+soma);	
	}
}
