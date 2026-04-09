package gestorDeRegistros;

import java.util.ArrayList;
import java.util.List;

public class Logger {

	// Paso 1: única instancia privada
	private static Logger instancia;

	// Lista para almacenar los mensajes
	private List<String> logs;

	// Constructor privado
	private Logger() {
		logs = new ArrayList<>();
	}

	// Método para obtener la instancia única
	public static Logger getInstancia() {
		if (instancia == null) {
			instancia = new Logger();
		}
		return instancia;
	}

	// Registrar un mensaje
	public void registrar(String mensaje) {
		logs.add("[INFO] " + mensaje);
	}

	// Mostrar todos los logs
	public void mostrarLogs() {
		for (String log : logs) {
			System.out.println(log);
		}
	}
}
