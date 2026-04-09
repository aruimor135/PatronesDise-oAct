package sistemaDeNotificaciones;

public class EmailNotificacion implements Notificacion {

	public void enviar(String mensaje) {
		System.out.println("Enviando Email: " + mensaje);
	}
}
