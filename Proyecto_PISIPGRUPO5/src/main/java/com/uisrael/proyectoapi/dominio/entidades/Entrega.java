package com.uisrael.proyectoapi.dominio.entidades;

import java.time.LocalDateTime;

public final class Entrega {

    private final int idEntrega;
    private final int entregadoPor;
    private final int recibidoPor;
    private final LocalDateTime fechaEntrega;
    private final String notas;
    private Orden fkOrden;
    
	public Entrega(int idEntrega, int entregadoPor, int recibidoPor, LocalDateTime fechaEntrega, String notas,
			Orden fkOrden) {
		super();
		this.idEntrega = idEntrega;
		this.entregadoPor = entregadoPor;
		this.recibidoPor = recibidoPor;
		this.fechaEntrega = fechaEntrega;
		this.notas = notas;
		this.fkOrden = fkOrden;
	}

	public Orden getFkOrden() {
		return fkOrden;
	}

	public void setFkOrden(Orden fkOrden) {
		this.fkOrden = fkOrden;
	}

	public int getIdEntrega() {
		return idEntrega;
	}

	public int getEntregadoPor() {
		return entregadoPor;
	}

	public int getRecibidoPor() {
		return recibidoPor;
	}

	public LocalDateTime getFechaEntrega() {
		return fechaEntrega;
	}

	public String getNotas() {
		return notas;
	}

	@Override
	public String toString() {
		return "Entrega [idEntrega=" + idEntrega + ", entregadoPor=" + entregadoPor + ", recibidoPor=" + recibidoPor
				+ ", fechaEntrega=" + fechaEntrega + ", notas=" + notas + ", fkOrden=" + fkOrden + "]";
	}
}
