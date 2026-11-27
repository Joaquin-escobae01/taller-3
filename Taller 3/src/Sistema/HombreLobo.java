package Sistema;

public class HombreLobo extends Monstruo implements Mordedor,Furioso
{
	private int Ferocidad;
	private int FaseLunar;
	public HombreLobo(String Tipo, int Vida, int Velocidad, int Fuerza, int Resistencia,int Ferocidad ,int FaseLunar)
	{
		super(Tipo, Vida, Velocidad, Fuerza, Resistencia);
		
		this.Ferocidad = Ferocidad;
		this.FaseLunar = FaseLunar;
		
	}
	
	
	
	public int getFerocidad() {
		return Ferocidad;
	}


	public int getFaseLunar() {
		return FaseLunar;
	}


	@Override
	public String enfurecerse() {
		// TODO Auto-generated method stub
		return "El hombre lobo usa Enfurecerse.";
	}
	@Override
	public String morder() {
		// TODO Auto-generated method stub
		return "El hombre lobo usa Morder.";
	}



	@Override
	public double aceptar(VisitorMinijuego visitor) {
		// TODO Auto-generated method stub
		return visitor.visitar(this);
	}

	@Override
	public String getDescripcion() {
		return super.getDescripcion() + " | Ferocidad " + Ferocidad + " | Luna " + FaseLunar;
	}

}