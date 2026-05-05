package Introducao;

import java.util.Scanner;

public class ExercicioCarro02 {

	public static void main(String[] args) {
		Carro c = new Carro("Toyota", "Corolla");
		Scanner ler = new Scanner(System.in);
		
		c.ligar();
		c.acelerar();
		c.setCor("Rosa");
		c.estado();
		
		int x=0;
		System.out.println("Digite o ano do carro");
		x=ler.nextInt();
		c.setAno(x);
		System.out.println("O ano atualizado do carro é: "+c.getAno());
		
				
		
		}

}
