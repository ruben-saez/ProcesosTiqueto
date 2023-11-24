package tiqueto.model;

import tiqueto.EjemploTicketMaster;

import java.util.concurrent.ThreadLocalRandom;

public class FanGrupo extends Thread {

	final WebCompraConciertos webCompra;
	int numeroFan;
	private String tabuladores = "\t\t\t\t";
	int entradasCompradas = 0;

	public FanGrupo(WebCompraConciertos web, int numeroFan) {
		super();
		this.numeroFan = numeroFan;
		this.webCompra = web;
	}

	@Override
	public void run() {

		while (webCompra.cerrarVenta==true&& entradasCompradas< EjemploTicketMaster.MAX_ENTRADAS_POR_FAN &&PromotoraConciertos.contadorReposicion<EjemploTicketMaster.TOTAL_ENTRADAS){
			mensajeFan("intento comprar una entrada");

					if (webCompra.comprarEntrada()) {
						entradasCompradas++;
						mensajeFan("¡ENTRADA COMPRADA!");

						try {
							Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
						} catch (InterruptedException e) {
							Thread.currentThread().interrupt();
							System.out.println("Thread interrupted: " + e);
						}
					} else {

						if (!webCompra.hayEntradas()) {
							mensajeFan("Jopelines, no puedo comprar mas entradas, se acabaron.");

							break; // Salir del bucle

			}
}
		}

	}

	public void dimeEntradasCompradas() {
		mensajeFan("Sólo he conseguido: " + entradasCompradas);
	}

	/**
	 * Método a usar para cada impresión por pantalla
	 * @param mensaje Mensaje que se quiere lanzar por pantalla
	 */
	private void mensajeFan(String mensaje) {
		System.out.println(System.currentTimeMillis() + "|" + tabuladores +" Fan "+this.numeroFan +": " + mensaje);
	}
}
