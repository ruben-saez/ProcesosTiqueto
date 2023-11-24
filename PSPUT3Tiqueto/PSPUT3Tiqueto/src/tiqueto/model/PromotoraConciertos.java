package tiqueto.model;

import tiqueto.EjemploTicketMaster;

import java.util.concurrent.ThreadLocalRandom;

public class PromotoraConciertos extends Thread {

	final WebCompraConciertos webCompra;
	public static int contadorReposicion=0;
	public PromotoraConciertos(WebCompraConciertos webCompra) {
		super();
		this.webCompra = webCompra;
	}

	@Override
	public void run() {

		do {
			mensajePromotor("Voy a ver si repongo entradas.");
			webCompra.reponerEntradas(EjemploTicketMaster.REPOSICION_ENTRADAS);

			try {
				Thread.sleep(ThreadLocalRandom.current().nextInt(3000, 8000));
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.out.println("Thread interrupted: " + e);
			}
			contadorReposicion=contadorReposicion+EjemploTicketMaster.REPOSICION_ENTRADAS;
			if (contadorReposicion >= EjemploTicketMaster.TOTAL_ENTRADAS) {
				mensajePromotor("Se acaba de superar el maximo de TOTAL_ENTRADAS, se cierra la venta");
				webCompra.cerrarVenta();
			}
		} while (contadorReposicion< EjemploTicketMaster.TOTAL_ENTRADAS);
	}

	/**
	 * Método a usar para cada impresión por pantalla
	 * @param mensaje Mensaje que se quiere lanzar por pantalla
	 */
	private void mensajePromotor(String mensaje) {
		System.out.println(System.currentTimeMillis() + "| Promotora: " + mensaje);

	}
}
