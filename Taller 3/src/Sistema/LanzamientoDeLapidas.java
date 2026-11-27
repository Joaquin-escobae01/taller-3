package Sistema;

public class LanzamientoDeLapidas extends MinijuegoBase{

	public LanzamientoDeLapidas(String nombre, String descripcion, String habilidadPremiada) {
		super(nombre, descripcion, habilidadPremiada);
	}

	@Override
	public double visitar(Zombi zombi) {
		// TODO Auto-generated method stub
		return zombi.getFuerza() * zombi.getResistencia() / 100.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// TODO Auto-generated method stub
		return vampiro.getFuerza() + vampiro.getVelocidadDeVuelo() / 4.0;
	}

	@Override
	public double visitar(Momia momia) {
		// TODO Auto-generated method stub
		return momia.getFuerza() + momia.getLongitudVendajes() / 10.0;
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// TODO Auto-generated method stub
		return hombreLobo.getFuerza() + hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 8.0;
	}

}
