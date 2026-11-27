package Sistema;

public abstract class MinijuegoBase implements Minijuego {
    private String nombre;
    private String descripcion;
    private String habilidadPremiada;

    public MinijuegoBase(String nombre, String descripcion, String habilidadPremiada) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.habilidadPremiada = habilidadPremiada;
    }

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getHabilidadPremiada() {
		return habilidadPremiada;
	}

   
}