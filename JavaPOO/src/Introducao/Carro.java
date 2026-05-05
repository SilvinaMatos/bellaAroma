package Introducao;

public class Carro {
	//atributos
	String marca;
	String modelo;
	String cor;
	int ano;
	boolean ligado;
	int  velocidade;
	
	//metodos
	public Carro (String marca, String modelo)
	{	
		this.ano=2026;
		this.marca=marca;
		this.modelo=modelo;
		
		
	}
	
	//comportamentos -> metodos
	public void ligar()
	{		
		if(this.ligado==true)
			System.out.println("Erro! O carro já está ligado");
		else
			this.ligado=true;
	}
	
	public void desligar()
	{	if(this.ligado==true)
		this.ligado=false;
	else
		System.out.println("Erro!! O carro já está desligado");
		}
	public void freiar()
	{	if(this.ligado==false)
		System.out.println("Erro!!Ligue o carro");
		else if(this.velocidade==0)
			System.out.println("Erro o carro já está parado");
		else
			this.velocidade-=5;
		
	}
	
	//metodos acessores e modificadores Gatters e Setters, com o botão direito>souce>genuate gatters and create
	
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public boolean getLigado() {
		return ligado;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void acelerar()
	{
		if(this.ligado==false)
			System.out.println("Erro!! ligue o carro!");
		else if(this.velocidade>450)
			System.out.println("Erro!! Velocidade Maxima");
		else
			this.velocidade+=5;//this.velocidade=this.velocidade+5
			}
	public void estado() {
		System.out.println("Marca: "+this.marca);
		System.out.println("Modelo: "+this.modelo);
		System.out.println("Cor: "+this.cor);
		System.out.println("Ano: "+this.ano);
		System.out.println("O carro está ligado? "+this.ligado);
		System.out.println("O carro está a  "+this.velocidade+"km/h");
	}
		
	}
		
