package Sistema;
/**
*
* Esta interfaz define el estado especial de "Regenerable" de un monstruo
* 
* 
* el objetivo de este contrato es el de establecer el estado Regenerable
* para las clases heredadas de monstruo con cada una teniendo un
* estado. En este caso, el metodo regenerarse se implementa como un 
* estado especial del monstruo
* 
* 
* s
*  @author Jaoquin Escobar 
* 	@version 1.0
* 
*/
public interface Regenerable 
{
	   /** Ejecuta la habilidad de regenerarse.
	     *
	     * PRE:
	     * - El programa debe comprobar que el monstruo implementa
	     *   la interfaz Regenerable antes de utilizar esta habilidad.
	     *
	     * POST:
	     * - Devuelve un String con el mensaje correspondiente
	     *   a la utilización de la habilidad.
	     * - No modifica el puntaje ni determina si la habilidad
	     *   fue efectiva en el minijuego.
	     *
	     * @return String con el mensaje de la habilidad.
	     */
	String regenerarse();
}
