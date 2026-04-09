package gestorDeRegistros;

public class ServicioPedidos {

	public void realizarAcciones() {
		Logger logger = Logger.getInstancia();
		logger.registrar("Pedido creado");
		logger.registrar("Pedido enviado");
	}
}
