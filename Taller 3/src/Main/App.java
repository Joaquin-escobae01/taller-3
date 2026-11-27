// Joaquin Escobar - 22.080.520-4 ICCI

package Main;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

import Sistema.CarreraDelCementerio;
import Sistema.CazaDeCalabazas;
import Sistema.Furioso;
import Sistema.HombreLobo;
import Sistema.Jugador;
import Sistema.LanzamientoDeLapidas;
import Sistema.Minijuego;
import Sistema.Momia;
import Sistema.Monstruo;
import Sistema.Mordedor;
import Sistema.Regenerable;
import Sistema.Resultado;
import Sistema.SobrevivirAlAmanecer;
import Sistema.Vampiro;
import Sistema.Volador;
import Sistema.Zombi;

public class App {


	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		ArrayList<Monstruo> monstruos = new ArrayList<>();
		ArrayList<Jugador> jugadores = new ArrayList<>();

		System.out.println("Cargando archivos...");
		monstruos = cargadorM(monstruos);
		jugadores = cargadorJ(jugadores);

		if (monstruos.isEmpty()) {
			System.out.println("[!] No hay monstruos válidos. Cerrando el programa.");
			input.close();
			return;
		}

		System.out.println( monstruos.size() + " monstruos cargados desde Monstruos.txt");
		System.out.println( jugadores.size() + " jugadores cargados desde Registros.txt");

		ArrayList<Minijuego> minijuegos = crearMinijuegos();

		System.out.println();
		System.out.println("=========================================");
		System.out.println("             SPOOKY SEASON");
		System.out.println("=========================================");

		boolean salir = false;
		while (!salir) {
			String nombre = verificador(input, jugadores);

			
			for (Monstruo m : monstruos) {
				m.setUsado(false);
			}
			int[] puntajes = new int[minijuegos.size()];
			for (int i = 0; i < puntajes.length; i++) {
				puntajes[i] = -1; 
			}
			LinkedList<Resultado> historial = new LinkedList<>();

			int opcionFinal = menuPrincipal(nombre, monstruos, minijuegos, jugadores, puntajes, historial, input);

			terminarSesion(nombre, jugadores, historial); 
			if (opcionFinal == 6) {
				salir = true;
			}
		}
		input.close();
	}

	
	private static int menuPrincipal(String nombre, ArrayList<Monstruo> monstruos, ArrayList<Minijuego> minijuegos,
			ArrayList<Jugador> jugadores, int[] puntajes, LinkedList<Resultado> historial, Scanner input) {
		int opcion;
		do {
			System.out.println();
			System.out.println("------ MENÚ PRINCIPAL (" + nombre + ") ------");
			System.out.println("1) Jugar un minijuego");
			System.out.println("2) Ver catálogo de monstruos");
			System.out.println("3) Ver historial de la sesión");
			System.out.println("4) Ver ranking de jugadores");
			System.out.println("5) Terminar sesión");
			System.out.println("6) Salir");
			opcion = leerOpcion(input, 1, 6);

			switch (opcion) {
			case 1:
				menuDeMinijuegos(minijuegos, monstruos, puntajes, historial, input);
				break;
			case 2:
				mostrarCatalogo(monstruos);
				break;
			case 3:
				mostrarHistorial(historial);
				break;
			case 4:
				mostrarRanking(jugadores);
				break;
			default:
				break; 
			}
		} while (opcion != 5 && opcion != 6);
		return opcion;
	}

	
	private static void menuDeMinijuegos(ArrayList<Minijuego> minijuegos, ArrayList<Monstruo> monstruos,
			int[] puntajes, LinkedList<Resultado> historial, Scanner input) {
		boolean terminado = false;
		while (!terminado) {
			System.out.println();
			System.out.println("------ MINIJUEGOS ------");
			for (int i = 0; i < minijuegos.size(); i++) {
				String estado;
				if (puntajes[i] == -1) {
					estado = "[PENDIENTE]";
				} else {
					estado = "[JUGADO - " + puntajes[i] + " pts]";
				}
				System.out.println((i + 1) + ") " + rellenar(minijuegos.get(i).getNombre(), 25) + estado);
			}
			System.out.println("0) Volver");

			int opcion = leerOpcion(input, 0, minijuegos.size());
			while (opcion != 0 && puntajes[opcion - 1] != -1) {
				System.out.println("[!] Ya jugaste " + minijuegos.get(opcion - 1).getNombre() + " en esta sesión.");
				opcion = leerOpcion(input, 0, minijuegos.size());
			}
			if (opcion == 0) {
				return;
			}
			terminado = jugarMinijuego(opcion - 1, minijuegos, monstruos, puntajes, historial, input);
		}
	}


	private static boolean jugarMinijuego(int indice, ArrayList<Minijuego> minijuegos, ArrayList<Monstruo> monstruos,
			int[] puntajes, LinkedList<Resultado> historial, Scanner input) {
		Minijuego minijuego = minijuegos.get(indice);

		System.out.println();
		System.out.println(minijuego.getNombre() + ": " + minijuego.getDescripcion());

		// Solo los monstruos que aún no se usan en esta sesión
		ArrayList<Monstruo> disponibles = new ArrayList<>();
		for (Monstruo m : monstruos) {
			if (!m.isUsado()) {
				disponibles.add(m);
			}
		}
		if (disponibles.isEmpty()) {
			System.out.println();
			System.out.println("[!] No quedan monstruos disponibles en esta sesión.");
			return true;
		}

		System.out.println();
		System.out.println("Elige el monstruo en el que te transformarás:");
		for (int i = 0; i < disponibles.size(); i++) {
			System.out.println((i + 1) + ") " + disponibles.get(i).getDescripcion());
		}
		System.out.println("0) Volver");
		int opcionMonstruo = leerOpcion(input, 0, disponibles.size());
		if (opcionMonstruo == 0) {
			return false;
		}
		Monstruo monstruo = disponibles.get(opcionMonstruo - 1);

		System.out.println();
		System.out.println("Te comes un dulce de dudosa procedencia...");
		double potencial = minijuego.calcularPotencial(monstruo); 
		System.out.println("Potencial para " + minijuego.getNombre() + ": " + formatear(potencial));

		
		ArrayList<String> habilidades = obtenerHabilidades(monstruo);
		System.out.println();
		System.out.println("¿Quieres usar una habilidad?");
		for (int i = 0; i < habilidades.size(); i++) {
			System.out.println((i + 1) + ") " + habilidades.get(i));
		}
		System.out.println("0) No usar habilidad");
		int opcionHabilidad = leerOpcion(input, 0, habilidades.size());

		String habilidadUsada = "Ninguna";
		double multiplicador = 1.0;
		if (opcionHabilidad != 0) {
			habilidadUsada = habilidades.get(opcionHabilidad - 1);
			System.out.println(usarHabilidad(monstruo, habilidadUsada));
			if (habilidadUsada.equals(minijuego.getHabilidadPremiada())) {
				System.out.println("¡La habilidad fue efectiva! Puntaje x1.5");
				multiplicador = 1.5;
			} else {
				System.out.println("La habilidad no tuvo efecto en este minijuego.");
			}
		}

		int puntaje = (int) Math.round(potencial * 10 * multiplicador);
		System.out.println();
		System.out.println(">> Puntaje obtenido: " + puntaje + " puntos");

		monstruo.setUsado(true);
		puntajes[indice] = puntaje;
		historial.add(new Resultado(minijuego.getNombre(), monstruo.getTipo(), habilidadUsada, puntaje));
		return true;
	}


	private static ArrayList<String> obtenerHabilidades(Monstruo monstruo) {
		ArrayList<String> habilidades = new ArrayList<>();
		if (monstruo instanceof Mordedor) {
			habilidades.add("Morder");
		}
		if (monstruo instanceof Volador) {
			habilidades.add("Volar");
		}
		if (monstruo instanceof Regenerable) {
			habilidades.add("Regenerarse");
		}
		if (monstruo instanceof Furioso) {
			habilidades.add("Enfurecerse");
		}
		return habilidades;
	}

	
	private static String usarHabilidad(Monstruo monstruo, String habilidad) {
		if (habilidad.equals("Morder")) {
			return ((Mordedor) monstruo).morder();
		} else if (habilidad.equals("Volar")) {
			return ((Volador) monstruo).volar();
		} else if (habilidad.equals("Regenerarse")) {
			return ((Regenerable) monstruo).regenerarse();
		} else if (habilidad.equals("Enfurecerse")) {
			return ((Furioso) monstruo).enfurecerse();
		}
		return "";
	}
	

	private static void mostrarCatalogo(ArrayList<Monstruo> monstruos) {
		System.out.println();
		System.out.println("------ CATÁLOGO DE MONSTRUOS ------");
		for (int i = 0; i < monstruos.size(); i++) {
			Monstruo m = monstruos.get(i);
			String estado = "[DISPONIBLE]";
			if (m.isUsado()) {
				estado = "[USADO]";
			}
			String habilidades = "";
			ArrayList<String> lista = obtenerHabilidades(m);
			for (int j = 0; j < lista.size(); j++) {
				if (j > 0) {
					habilidades = habilidades + ", ";
				}
				habilidades = habilidades + lista.get(j);
			}
			System.out.println((i + 1) + ") " + m.getDescripcion());
			System.out.println("   Habilidades: " + habilidades + " | " + estado);
		}
	}

	private static void mostrarHistorial(LinkedList<Resultado> historial) {
		System.out.println();
		System.out.println("------ HISTORIAL DE LA SESIÓN ------");
		if (historial.isEmpty()) {
			System.out.println("Aún no has jugado ningún minijuego en esta sesión.");
			return;
		}
		int numero = 1;
		for (Resultado r : historial) {
			System.out.println(numero + ". " + rellenar(r.getMinijuego(), 22) + " | " + rellenar(r.getMonstruo(), 10)
					+ " | Habilidad: " + rellenar(r.getHabilidad(), 11) + " | " + r.getPuntaje() + " pts");
			numero++;
		}
		System.out.println("Puntaje acumulado: " + puntajeTotal(historial) + " pts");
	}

	private static void mostrarRanking(ArrayList<Jugador> jugadores) {
		System.out.println();
		System.out.println("------ RANKING ------");
		if (jugadores.isEmpty()) {
			System.out.println("Aún no hay jugadores registrados.");
			return;
		}
		ArrayList<Jugador> ordenados = ordenarRanking(jugadores);
		int ancho = 0;
		for (Jugador j : ordenados) {
			if (j.getNombre().length() > ancho) {
				ancho = j.getNombre().length();
			}
		}
		for (int i = 0; i < ordenados.size(); i++) {
			Jugador j = ordenados.get(i);
			System.out.println((i + 1) + ". " + rellenar(j.getNombre(), ancho + 2) + j.getPuntaje());
		}
	}


	private static ArrayList<Jugador> ordenarRanking(ArrayList<Jugador> jugadores) {
		ArrayList<Jugador> copia = new ArrayList<>(jugadores);
		for (int i = 0; i < copia.size() - 1; i++) {
			for (int j = 0; j < copia.size() - 1 - i; j++) {
				Jugador a = copia.get(j);
				Jugador b = copia.get(j + 1);
				if (debeIrDespues(a, b)) {
					copia.set(j, b);
					copia.set(j + 1, a);
				}
			}
		}
		return copia;
	}

	
	private static boolean debeIrDespues(Jugador a, Jugador b) {
		if (a.getPuntaje() != b.getPuntaje()) {
			return a.getPuntaje() < b.getPuntaje();
		}
		return a.getNombre().compareToIgnoreCase(b.getNombre()) > 0;
	}

	

	private static int puntajeTotal(LinkedList<Resultado> historial) {
		int total = 0;
		for (Resultado r : historial) {
			total += r.getPuntaje();
		}
		return total;
	}

	
	private static void terminarSesion(String nombre, ArrayList<Jugador> jugadores, LinkedList<Resultado> historial) {
		int total = puntajeTotal(historial);
		System.out.println();
		System.out.println("Sesión terminada. Puntaje total: " + total + " puntos.");

		if (historial.isEmpty()) {
			System.out.println("No jugaste ningún minijuego, no se guardó registro.");
			System.out.println();
			return;
		}

		Jugador existente = buscarJugador(jugadores, nombre);
		if (existente == null) {
			jugadores.add(new Jugador(nombre, total));
			System.out.println("Nuevo jugador registrado con " + total + " puntos.");
		} else if (total > existente.getPuntaje()) {
			System.out.println("¡Felicitaciones! Superaste tu récord anterior (" + existente.getPuntaje() + ").");
			existente.setPuntaje(total);
		} else {
			System.out.println("No superaste tu récord (" + existente.getPuntaje() + "). ¡Suerte para la próxima!");
		}
		guardarRegistros(jugadores);
		System.out.println();
	}

	private static void guardarRegistros(ArrayList<Jugador> jugadores) {
		try (BufferedWriter escritor = new BufferedWriter(new FileWriter("Registros.txt"))) {
			for (Jugador j : jugadores) {
				escritor.write(j.getNombre() + ";" + j.getPuntaje());
				escritor.newLine();
			}
			System.out.println("Registros guardados en Registros.txt.");
		} catch (IOException e) {
			System.out.println("[!] No se pudo guardar Registros.txt.");
		}
	}

	private static Jugador buscarJugador(ArrayList<Jugador> jugadores, String nombre) {
		for (int i = 0; i < jugadores.size(); i++) {
			if (jugadores.get(i).getNombre().equals(nombre)) {
				return jugadores.get(i);
			}
		}
		return null;
	}


	private static String verificador(Scanner input, ArrayList<Jugador> jugadores) {
		String nombre;
		while (true) {
			System.out.print("Ingrese su nombre de usuario: ");
			nombre = leerLinea(input);
			if (nombre.isEmpty()) {
				System.out.println("[!] El nombre no puede estar vacío.");
			} else if (nombre.contains(";")) {
				System.out.println("[!] El nombre no puede contener ';'.");
			} else {
				break;
			}
		}

		Jugador encontrado = buscarJugador(jugadores, nombre);
		System.out.println();
		if (encontrado != null) {
			System.out.println("¡Bienvenido de vuelta, " + nombre + "! Tu récord actual es de "
					+ encontrado.getPuntaje() + " puntos.");
		} else {
			System.out.println("¡Bienvenido, " + nombre + "! Es tu primera vez jugando.");
		}
		return nombre;
	}


	public static ArrayList<Minijuego> crearMinijuegos() {
		ArrayList<Minijuego> minijuegos = new ArrayList<>();
		minijuegos.add(new CarreraDelCementerio("Carrera del Cementerio",
				"Recorre el cementerio de punta a punta antes de que el sepulturero te vea.", "Volar"));
		minijuegos.add(new CazaDeCalabazas("Caza de Calabazas",
				"Muerde la mayor cantidad de calabazas del huerto en 60 segundos.", "Morder"));
		minijuegos.add(new LanzamientoDeLapidas("Lanzamiento de Lápidas", "Lanza una lápida lo más lejos posible.",
				"Enfurecerse"));
		minijuegos.add(new SobrevivirAlAmanecer("Sobrevivir al Amanecer",
				"Aguanta en pie cuando salgan los primeros rayos de sol.", "Regenerarse"));
		return minijuegos;
	}

	private static ArrayList<Jugador> cargadorJ(ArrayList<Jugador> jugadores) {
		try {
			Scanner scanner = new Scanner(new File("Registros.txt"));
			while (scanner.hasNextLine()) {
				String linea = scanner.nextLine().trim();
				if (linea.isEmpty()) {
					continue;
				}
				String[] partes = linea.split(";");
				boolean valida = false;
				if (partes.length == 2 && !partes[0].isEmpty()) {
					try {
						int puntaje = Integer.parseInt(partes[1]);
						if (puntaje >= 0) {
							jugadores.add(new Jugador(partes[0], puntaje));
							valida = true;
						}
					} catch (NumberFormatException e) {
						// puntaje no numérico: la línea se descarta
					}
				}
				if (!valida) {
					System.out.println("[!] Línea descartada en Registros.txt: " + linea);
				}
			}
			scanner.close();
		} catch (FileNotFoundException e) {
			System.out.println("[!] No se encontró Registros.txt. Se creará al guardar.");
		}
		return jugadores;
	}

	public static ArrayList<Monstruo> cargadorM(ArrayList<Monstruo> monstruos) {
		try {
			Scanner scanner = new Scanner(new File("Monstruos.txt"));

			while (scanner.hasNextLine()) {
				String linea = scanner.nextLine().trim();
				if (linea.isEmpty()) {
					continue;
				}

				String[] partes = linea.split(";");
				int largo = partes.length;
				Monstruo m = null;

				try {
					if (largo >= 6) {
						String tipo = partes[0];
						int vida = Integer.parseInt(partes[1]);
						int velocidad = Integer.parseInt(partes[2]);
						int fuerza = Integer.parseInt(partes[3]);
						int resistencia = Integer.parseInt(partes[4]);
						if (enRango(vida, 1, 200) && enRango(velocidad, 1, 100) && enRango(fuerza, 1, 100)
								&& enRango(resistencia, 1, 100)) {
							switch (tipo) {
							case "Zombi":
								if (largo == 6) {
									int fuerzaDeMordida = Integer.parseInt(partes[5]);
									if (enRango(fuerzaDeMordida, 1, 100)) {
										m = new Zombi(tipo, vida, velocidad, fuerza, resistencia, fuerzaDeMordida);
									}
								}
								break;
							case "Vampiro":
								if (largo == 7) {
									int velocidadDeVuelo = Integer.parseInt(partes[5]);
									int resistenciaAlSol = Integer.parseInt(partes[6]);
									if (enRango(velocidadDeVuelo, 1, 100) && enRango(resistenciaAlSol, 1, 100)) {
										m = new Vampiro(tipo, vida, velocidad, fuerza, resistencia, velocidadDeVuelo,
												resistenciaAlSol);
									}
								}
								break;
							case "Momia":
								if (largo == 6) {
									int longitudVendajes = Integer.parseInt(partes[5]);
									if (enRango(longitudVendajes, 1, 300)) {
										m = new Momia(tipo, vida, velocidad, fuerza, resistencia, longitudVendajes);
									}
								}
								break;
							case "HombreLobo":
								if (largo == 7) {
									int ferocidad = Integer.parseInt(partes[5]);
									int faseLunar = Integer.parseInt(partes[6]);
									if (enRango(ferocidad, 1, 100) && enRango(faseLunar, 1, 4)) {
										m = new HombreLobo(tipo, vida, velocidad, fuerza, resistencia, ferocidad,
												faseLunar);
									}
								}
								break;
							default:
								break; 
							}
						}
					}
				} catch (NumberFormatException e) {
					
				}

				if (m != null) {
					monstruos.add(m);
				} else {
					System.out.println("[!] Línea descartada: " + linea);
				}
			}
			scanner.close();

		} catch (FileNotFoundException e) {
			System.out.println("[!] No se encontró Monstruos.txt");
		}
		return monstruos;
	}

	private static boolean enRango(int valor, int min, int max) {
		return valor >= min && valor <= max;
	}

	
	private static String leerLinea(Scanner input) {
		if (!input.hasNextLine()) {
			System.out.println();
			System.out.println("[!] No hay más entrada. Cerrando el programa.");
			System.exit(0);
		}
		return input.nextLine();
	}

	
	private static int leerOpcion(Scanner input, int min, int max) {
		while (true) {
			System.out.print("> ");
			String texto = leerLinea(input);
			try {
				int opcion = Integer.parseInt(texto);
				if (opcion >= min && opcion <= max) {
					return opcion;
				}
				System.out.println("[!] Opción fuera de rango. Intente nuevamente.");
			} catch (NumberFormatException e) {
				System.out.println("[!] Debe ingresar un número. Intente nuevamente.");
			}
		}
	}

	
	private static String formatear(double valor) {
		return String.format("%.2f", valor).replace(',', '.');
	}


	private static String rellenar(String texto, int ancho) {
		while (texto.length() < ancho) {
			texto = texto + " ";
		}
		return texto;
	}
}
