package Sistema;

public class Vampiro extends Monstruo implements Mordedor,Volador
{
	private int VelocidadDeVuelo;
	private int ResistenciaAlSol;
	
	public Vampiro(String Tipo, int Vida, int Velocidad, int Fuerza, int Resistencia,int VelocidadDeVuelo, int ResistenciaAlSol) 
	{
		super(Tipo, Vida, Velocidad, Fuerza, Resistencia);
		this.VelocidadDeVuelo = VelocidadDeVuelo;
		this.ResistenciaAlSol = ResistenciaAlSol;
	}


	public int getVelocidadDeVuelo() {
		return VelocidadDeVuelo;
	}

	public int getResistenciaAlSol() {
		return ResistenciaAlSol;
	}
	@Override
	public String volar() {
		// TODO Auto-generated method stub
		return "El vampiro usa Volar.";
	}

	@Override
	public String morder() {
		// TODO Auto-generated method stub
		return "El vampiro usa Morder.";
	}


	@Override
	public double aceptar(VisitorMinijuego visitor) {
		// TODO Auto-generated method stub
		return visitor.visitar(this);
	}
	@Override
	public String getDescripcion() 
	{
		return super.getDescripcion() + " | Vuelo " + VelocidadDeVuelo + " | Sol " + ResistenciaAlSol; 
	}


}
