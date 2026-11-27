package Sistema;

public class Momia extends Monstruo implements Regenerable,Furioso {
	
	private int LongitudVendajes;
	public Momia(String Tipo, int Vida, int Velocidad,int Fuerza, int Resistencia,int LongitudVendajes) 
	{
		super(Tipo, Vida, Velocidad, Fuerza, Resistencia);
		this.LongitudVendajes = LongitudVendajes;
	}
	
	public int getLongitudVendajes() {
		return LongitudVendajes;
	}
	
	
	@Override
	public String enfurecerse() {
		// TODO Auto-generated method stub
		return "La momia usa Enfurecerse.";
	}
	@Override
	public String regenerarse() {
		// TODO Auto-generated method stub
		return "La momia usa Regenerarse.";
	}

	@Override
	public double aceptar(VisitorMinijuego visitor) {
		// TODO Auto-generated method stub
		return visitor.visitar(this);
	}
	@Override
	public String getDescripcion() 
	{
		return super.getDescripcion() + " | Vendajes " + LongitudVendajes; 
	}
}
