package com.uisrael.clienteconsumo.model.dto.response;

import java.time.LocalDateTime;

public class DiagnosticoResponseDTO {
	   private int idOrdenInterna;
	    private int tecnicoId;
	    private int estadoId;
	    private String diagnostico;
	    private String observaciones;
	    private int creadoPor;
	    private LocalDateTime creadoEn;
}
