package sistemaDeNotificaciones;

public class PushNotificacion implements Notificacion {

	public void enviar(String mensaje) {
		System.out.println("Enviando Push: " + mensaje);
	}
}
