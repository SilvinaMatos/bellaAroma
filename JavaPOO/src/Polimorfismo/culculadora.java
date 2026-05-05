package Polimorfismo;

public class culculadora {
	private double n1=89;
	private double n2=102;
		
	public void somar()
	{
		System.out.println("A soma é: "+(n1+n2));
	}
	public void somar(int x,int y)
	{
		this.n1=x;
		this.n2=y;
		System.out.println("A soma é: "+(n1+n2));
	}
	public void somar(double x, double y)
	{
		this.n1=y;
		this.n2=x;
		System.out.println("A soma é: "+(n2+n1));
		}
	public void subtrair()
	{
		System.out.println("A subtração é: "+(n2-n1));
	}
	public void subtrair(double x, double y)
	{
		this.n1=x;
		this.n2=y;
		System.out.println("A subtração é: "+(n2-n1));
		}
	public void subtrair(int x, double y)
	{
		this.n1=x;
		this.n2=y;
		System.out.println("A subtração é: "+(n2-n1));
		}
	public void multiplicar()
	{
		System.out.println("A multiplicação é: "+(n1*n2));
	}
	public void multiplicar(double x)
	{
		this.n1=x;
		System.out.println("A multiplicação é: "+(n1*n2));
	}
	public void multiplicar(int x)
	{
		this.n1=x;
		System.out.println("A multiplicação é: "+(n1*n2));
	}
	public void dividir()
	{
		System.out.println("A multiplicação é: "+(n1/n2));
	}
	public void dividir(double x, double y)
	{
		this.n1=x;
		this.n2=y;
		System.out.println("A multiplicação é: "+(n1/n2));
	}
	public void dividir(int x)
	{
		this.n2=x;
		System.out.println("A multiplicação é: "+(n1/n2));
	}
	public double getN1() {
		return n1;
	}
	public double getN2() {
		return n2;
	}
	}
