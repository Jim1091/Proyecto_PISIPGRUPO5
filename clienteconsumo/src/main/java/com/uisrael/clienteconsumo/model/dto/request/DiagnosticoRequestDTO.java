package com.uisrael.clienteconsumo.model.dto.request;

import java.time.LocalDateTime;

public class DiagnosticoRequestDTO {
    private int idOrdenInterna;
    private int tecnicoId;
    private int estadoId;
    private String diagnostico;
    private String observaciones;
    private int creadoPor;
    private LocalDateTime creadoEn;
}
