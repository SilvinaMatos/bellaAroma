package Polimorfismo;

public class ExemploSobrecarga {

	public static void main(String[] args) {
		Soma s = new Soma();
		s.somar();
		s.somar(4.9);
		s.somar(60);
		s.somar(3.4, 14.3);
		s.somar(3.14, 51);
		

	}

}
