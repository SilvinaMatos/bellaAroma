package Introducao;

public class Caneta {
	
	//Caracteristicas -> Atributos
	// abstração é abstrair apenas aquelas caracteristicas relevantes para a situação
	String cor;
	double ponta;
	int carga;
	boolean tampada;
	
	//Metodo Construtor
	public Caneta()
	{
		this.carga=100;
		this.tampada=true;
//		this.cor=cor;
//		this.ponta=ponta;
	}
	public Caneta(String cor)
	{
		this.cor=cor;
		this.carga=100;
		this.tampada=true;
	}
	public Caneta(String cor, double ponta)
	{
		this.ponta=ponta;
		this.cor=cor;
		this.carga=100;
		this.tampada=true;
	}	
	//Comportamentos -> Metodos
	public void tampar() //metodo void não tem retorno
	{
		if(this.tampada==true)
			System.out.println("Erro...");
		else
			this.tampada=true;
	}
	public void destampar()
	{
		if(this.tampada==true)
		{
			this.tampada=false;
		}
		else
			System.out.println("Erro... caneta destampada");
	}
	public void escrever() {
		if(this.tampada==true)
			System.out.println("Erro, caneta tampada");
		else if(this.carga==0)
			System.out.println("Erro, caneta sem carga");
		else
		{
			System.out.println("Escrevendo...");
			this.carga-=5;
			}
	}
	public void estado() {
		System.out.println("Cor: "+this.cor);
		System.out.println("Ponta: "+this.ponta);
		System.out.println("Tampada? "+this.tampada);
		System.out.println("Carga: "+this.carga+"%");
		
		
		
		}   }
