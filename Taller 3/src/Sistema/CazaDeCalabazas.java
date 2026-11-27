package Sistema;

public class CazaDeCalabazas extends MinijuegoBase{

	public CazaDeCalabazas(String nombre, String descripcion, String habilidadPremiada) {
		super(nombre, descripcion, habilidadPremiada);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double visitar(Zombi zombi) {
		// TODO Auto-generated method stub
		return zombi.getFuerzaDeMordida() * zombi.getVida() / 100.0 + zombi.getResistencia() / 2.0;
	}

	@Override
	public double visitar(Vampiro vampiro) {
		// TODO Auto-generated method stub
		return (vampiro.getFuerza() + vampiro.getVelocidad()) / 3.0;
	}

	@Override
	public double visitar(Momia momia) {
		// TODO Auto-generated method stub
		return momia.getLongitudVendajes() * momia.getFuerza() / 200.0;
	}

	@Override
	public double visitar(HombreLobo hombreLobo) {
		// TODO Auto-generated method stub
		return hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 4.0 + hombreLobo.getVelocidad() / 4.0;
	}

	
	
}
