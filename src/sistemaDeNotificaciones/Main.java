package sistemaDeNotificaciones;

import java.util.Scanner;

public class Main {

	public void show() {

		Scanner scanner = new Scanner(System.in);
		System.out.print("Ingrese tipo de notificación (email/sms/push): ");
		String tipo = scanner.nextLine();

		NotificacionFactory factory = new NotificacionFactory();
		Notificacion notificacion = factory.crearNotificacion(tipo);
		notificacion.enviar("Hola, esto es una prueba de notificación.");
	}

	public static void main(String[] args) {
		new Main().show();
	}
}
