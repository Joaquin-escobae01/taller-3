package Sistema;

public class SobrevivirAlAmanecer extends MinijuegoBase {

	public SobrevivirAlAmanecer(String nombre, String descripcion, String habilidadPremiada) {
		super(nombre, descripcion, habilidadPremiada);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double visitar(Zombi zombi) {
		// TODO Auto-generated method stub	
		 return zombi.getResistencia() * zombi.getVida() / 100.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// TODO Auto-generated method stub
		return vampiro.getResistencia() * vampiro.getResistenciaAlSol() / 100.0;
	}

	@Override
	public double visitar(Momia momia) {
		// TODO Auto-generated method stub
		return(momia.getResistencia() + momia.getVida()) / 2.0 * (1 + momia.getLongitudVendajes() / 300.0);
	}
	@Override
	public double visitar(HombreLobo hombreLobo) {
		// TODO Auto-generated method stub
		return (hombreLobo.getResistencia() + hombreLobo.getVida()) / 2.0 * (5 - hombreLobo.getFaseLunar()) / 4.0;
	}

	

}
