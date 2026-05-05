package Polimorfismo;

public class ExCalculadora01 {

	public static void main(String[] args) {
		culculadora c = new culculadora();
		c.dividir();
		c.dividir(80);
		c.dividir(3.8, 9.2);
		c.multiplicar();
		c.multiplicar(8.9);
		c.multiplicar(5);
		c.somar();
		c.somar(9.7, 11.7);
		c.somar(90, 6);
		c.subtrair();
		c.subtrair(4.9, 8.9);
		c.subtrair(90, 7.7);
		
	}

}
