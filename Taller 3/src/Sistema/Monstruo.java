package Sistema;

public abstract class Monstruo 
{
	private String Tipo;
	private int Vida;
	private int Velocidad;
	private int Fuerza;
	private int Resistencia;
	
	public Monstruo(String Tipo, int Vida, int Velocidad, int Fuerza, int Resistencia )
	{
		this.Tipo = Tipo;
		this.Vida = Vida;
		this.Velocidad = Velocidad;
		this.Fuerza = Fuerza;
		this.Resistencia = Resistencia;
		
	}
	public abstract double aceptar(VisitorMinijuego visitor);

	public String getDescripcion() {
	    return Tipo + " | Vida " + Vida + " | Vel " + Velocidad
	            + " | Fue " + Fuerza + " | Res " + Resistencia;
	}
	
	public String getTipo() {
		return Tipo;
	}

	public void setTipo(String tipo) {
		Tipo = tipo;
	}

	public int getVida() {
		return Vida;
	}

	public void setVida(int vida) {
		Vida = vida;
	}

	public int getVelocidad() {
		return Velocidad;
	}

	public void setVelocidad(int velocidad) {
		Velocidad = velocidad;
	}

	public int getFuerza() {
		return Fuerza;
	}

	public void setFuerza(int fuerza) {
		Fuerza = fuerza;
	}

	public int getResistencia() {
		return Resistencia;
	}

	public void setResistencia(int resistencia) {
		Resistencia = resistencia;
	}
	private boolean usado = false;
	public boolean isUsado() { return usado; }
	public void setUsado(boolean usado) { this.usado = usado; }
	
}
	