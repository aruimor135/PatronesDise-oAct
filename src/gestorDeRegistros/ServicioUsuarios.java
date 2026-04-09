package gestorDeRegistros;

public class ServicioUsuarios {

	public void realizarAcciones() {
		Logger logger = Logger.getInstancia();
		logger.registrar("Usuario creado");
		logger.registrar("Usuario eliminado");
	}
}
