package Sistema;

public class Jugador {
	private String Nombre;
	private int Puntaje;
	public Jugador(String Nombre, int Puntaje) {
		this.Nombre = Nombre;
		this.Puntaje = Puntaje;
	}
	public int getPuntaje() {
		return Puntaje;
	}
	public void setPuntaje(int puntaje) {
		Puntaje = puntaje;
	}
	public String getNombre() {
		return Nombre;
	}
}
