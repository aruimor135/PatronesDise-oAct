package sistemaDeNotificaciones;

public class NotificacionFactory {

	public Notificacion crearNotificacion(String tipo) {
		switch (tipo.toLowerCase()) {
		case "email":
			return new EmailNotificacion();
		case "sms":
			return new SmsNotificacion();
		case "push":
			return new PushNotificacion();
		default:
			throw new IllegalArgumentException("Tipo de notificación no válido");
		}
	}
}
