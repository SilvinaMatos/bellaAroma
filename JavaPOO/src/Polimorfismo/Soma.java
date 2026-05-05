package Polimorfismo;

public class Soma {
	private double n1=55;
	private double n2=28;
	//polimorfismo sobrecarga dois ou mais metodos na mesma classe porém com assinaturas(parametros) diferentes
	public void somar()
	{
		System.out.println("A soma é: "+(n1+n2));
	}
	public void somar(int x)
	{
		this.n1=x;
		System.out.println("A soma é: "+(n1+n2));
	}
	public void somar(double x)
	{
		this.n1=x;
		System.out.println("A soma é: "+(n1+n2));
		}
	public void somar(int x, int y) {
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é "+(n1+n2));
		}
	public void somar(int x, double y) {
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é "+(n1+n2));
	}
	public void somar(double y, int x) {
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é "+(n1+n2));
	}
	public void somar(double y, double x) {
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é "+(n1+n2));
	}
	public void somar(double x, double y, int z) {
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é "+(n1+n2));
	}
	public double getN1() {
		return n1;
	}
	public double getN2() {
		return n2;
	}
}
