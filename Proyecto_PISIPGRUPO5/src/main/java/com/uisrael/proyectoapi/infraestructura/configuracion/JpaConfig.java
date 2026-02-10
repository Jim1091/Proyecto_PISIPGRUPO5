package com.uisrael.proyectoapi.infraestructura.configuracion;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing // Registro automático de fechas
public class JpaConfig {
}