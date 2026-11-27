package Sistema;

public class CarreraDelCementerio extends MinijuegoBase{

	public CarreraDelCementerio(String nombre, String descripcion, String habilidadPremiada) {
		super(nombre, descripcion, habilidadPremiada);
	
	
	}
	@Override
	public double visitar(Zombi zombi) {
		// TODO Auto-generated method stub
		return (double) zombi.getVelocidad() * zombi.getResistencia() / 100;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// TODO Auto-generated method stub
	return (vampiro.getVelocidad() + 2.0 * vampiro.getVelocidadDeVuelo()) / 2;
	}

	@Override
	public double visitar(Momia momia) {
		// TODO Auto-generated method stub
		return momia.getVelocidad() * 100.0 / (100 + momia.getLongitudVendajes());
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// TODO Auto-generated method stub
		return (hombreLobo.getVelocidad() + hombreLobo.getFerocidad() / 5.0) * hombreLobo.getFaseLunar() / 4.0;
	}


}
