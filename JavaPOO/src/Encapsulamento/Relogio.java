package Encapsulamento;

public class Relogio implements InterRelogio {

	public int getAlarme() {
		return alarme;
	}

	private int horas;
	private int minutos;
	private int alarme;
	private boolean ligado;
	
	@Override
	public void mudarHoras(int hora) {
		if(hora<=0 && hora<=23)
			this.horas=hora;
		else
			System.out.println("Hora invalida");
		
	}

	@Override
	public void mudarMinutos(int minuto) {
		if(minuto<=0 && minuto<=60)
			this.minutos=minuto;
		else
			System.out.println("Minutos invalidos!!!");
		
	}

	@Override
	public void mostrarHora() {
			System.out.println(this.horas);
		
	}

	@Override
	public void mostrarMinuto() {
			System.out.println(this.minutos);
		
	}

	@Override
	public void soarAlarme() {
		if(this.ligado==true && this.alarme==06);
		System.out.println("Acorda!!!!");
		
	}

	@Override
	public void ligar() {
		// TODO Auto-generated method stub
		
	}
	
	}

	
