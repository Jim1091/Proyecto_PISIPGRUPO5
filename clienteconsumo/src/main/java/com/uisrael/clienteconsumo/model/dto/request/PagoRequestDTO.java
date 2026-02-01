package com.uisrael.clienteconsumo.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PagoRequestDTO {

    private BigDecimal monto;
    private String metodoPago;
    private LocalDateTime fechaPago;
    private int registradoPor;
	
}
