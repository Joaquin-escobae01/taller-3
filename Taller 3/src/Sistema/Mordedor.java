package Sistema;
/**
 *
 * Esta interfaz define el estado especial de "Mordedor" de un monstruo
 * 
 * 
 * el objetivo de este contrato es el de establecer el estado Mordedor
 * para las clases heredadas de monstruo con cada una teniendo un
 * estado. En este caso, el metodo morder se implementa como un 
 * estado especial del monstruo
 * 
 * 
 * s
 *  @author Jaoquin Escobar 
 * 	@version 1.0
 * 
 */
public interface Mordedor 
{
	  /**
     * Ejecuta la habilidad de morder.
     *
     * PRE:
     * - El programa debe comprobar que el monstruo implementa
     *   la interfaz Mordedor antes de utilizar esta habilidad.
    *
    * POST:
    * - Devuelve un String con el mensaje correspondiente
    *   a la utilización de la habilidad.
    * - No modifica el puntaje ni determina si la habilidad
    *   fue efectiva en el minijuego.
    *
    * @return String con el mensaje de la habilidad.
    */
	String morder();
}
