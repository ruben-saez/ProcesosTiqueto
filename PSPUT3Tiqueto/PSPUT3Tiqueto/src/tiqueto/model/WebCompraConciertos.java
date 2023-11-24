package tiqueto.model;

import tiqueto.EjemploTicketMaster;
import tiqueto.IOperacionesWeb;

public class WebCompraConciertos implements IOperacionesWeb{
	private int entradasRestantes=0;
	public boolean cerrarVenta = true;


	public WebCompraConciertos() {
		super();
	}


	@Override
	public synchronized boolean comprarEntrada() {
		if (cerrarVenta==true) {
			while (entradasRestantes <= 0&&cerrarVenta) {
				try {
					mensajeWeb("Esperando a que haya entradas");
					wait();
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}

			}
			if (entradasRestantes > 0&&cerrarVenta) {
				entradasRestantes--;
				mensajeWeb("Entrada comprada con éxito. Entradas restantes: " + entradasRestantes);
				notifyAll();
				return true;
			}
		}
		return false;
	}

	@Override
	public synchronized int reponerEntradas(int numeroEntradas) {
		while (entradasRestantes > 0 && cerrarVenta) {
			try {
				mensajeWeb("Todavía hay entradas disponibles o la venta está abierta, esperando...");
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.out.println("Thread interrupted: " + e);
			}
		}

		entradasRestantes += numeroEntradas;
		mensajeWeb("Reposición de entradas realizada. Entradas restantes: " + entradasRestantes);


		notifyAll();

		return entradasRestantes;
	}

	@Override
	public synchronized void cerrarVenta() {
		cerrarVenta = false;
		// VENTA CERRADA NO MODIFICAR ESTE METODO
		mensajeWeb("Venta cerrada. No se pueden comprar más entradas.");
		notifyAll();

	}

	@Override
	public synchronized boolean hayEntradas() {

		if (cerrarVenta) {
			return false;
		}

		/*while (entradasRestantes <= 0) {
			try {mensajeWeb("Todavía hay entradas disponibles o la venta está abierta, esperando...");
				wait(); //Esperan hasta q repongannn
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}*/

		// Retorna true si la venta no está cerrada y hay entradas disponibles
		return !cerrarVenta;
	}

	@Override
	public synchronized int entradasRestantes() {
		return entradasRestantes;
	}

	/**
	 * Método a usar para cada impresión por pantalla.
	 *
	 * @param mensaje Mensaje que se quiere lanzar por pantalla
	 */
	private void mensajeWeb(String mensaje) {
		System.out.println(System.currentTimeMillis() + "| WebCompra: " + mensaje);
	}

}
