package Sistema;



public class Zombi extends Monstruo implements Mordedor,Regenerable
{
	private int FuerzaDeMordida;
	
	public Zombi(String Tipo, int Vida, int Velocidad, int Fuerza, int Resistencia, int FuerzaDeMordida) 
	{
		super(Tipo, Vida, Velocidad, Fuerza, Resistencia);
		this.FuerzaDeMordida = FuerzaDeMordida;
		
	}

	public int getFuerzaDeMordida() {
		return FuerzaDeMordida;
	}

	@Override
	public String regenerarse() {
		// TODO Auto-generated method stub
		return "El zombi usa Regenerarse.";
	}

	@Override
	public String morder() {
		// TODO Auto-generated method stub
		return "El zombi usa Morder.";
	}

	@Override
	public double aceptar(VisitorMinijuego visitor) {
		// TODO Auto-generated method stub
		return visitor.visitar(this);
	}
	@Override
	public String getDescripcion() 
	{
		return super.getDescripcion() + " | Mordida " + FuerzaDeMordida;
	}
	
	
}
