package gestorDeRegistros;

public class Main {

	public void show() {

		ServicioUsuarios servicioUsuarios = new ServicioUsuarios();
		ServicioPedidos servicioPedidos = new ServicioPedidos();

		servicioUsuarios.realizarAcciones();
		servicioPedidos.realizarAcciones();

		// Mostrar todos los logs
		Logger.getInstancia().mostrarLogs();
	}

	public static void main(String[] args) {
		new Main().show();
	}
}
