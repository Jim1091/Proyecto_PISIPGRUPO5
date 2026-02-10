package com.uisrael.clienteconsumo.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrdenRequestDTO {

    private String codigoOrden;

    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaSalida;
    private String detalleProblema;
    private String observaciones;
    private BigDecimal totalCobro;
    private Boolean pagado;
    private Boolean estado;
    private String estadoOrden;

    private ClienteRequestDTO fkCliente;
    private UsuarioRequestDTO fkUsuario;
}
