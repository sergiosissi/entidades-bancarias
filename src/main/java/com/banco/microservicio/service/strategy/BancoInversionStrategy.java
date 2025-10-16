package com.banco.microservicio.service.strategy;

import com.banco.microservicio.model.Banco;
import org.springframework.stereotype.Component;

@Component
public class BancoInversionStrategy implements ClasificacionStrategy {

    @Override
    public String getDescripcion() {
        return "Banco de Inversión: Especializado en mercados de capitales, M&A y gestión de activos.";
    }

    @Override
    public void aplicarReglasDeCreacion(Banco banco) {
        // Regla: Los bancos de inversión deben ser sociedades anónimas con alta capitalización.

        if (!banco.getNombre().toLowerCase().contains("capital")) {
            System.out.println("REGLA INVERSION: Se recomienda incluir 'Capital' en el nombre para reflejar el enfoque.");
        }

        // Regla: No deben ser de fundación demasiado reciente
        if (banco.getAnioFundacion() > 2010) {
            throw new IllegalArgumentException("Los bancos de inversión deben tener una trayectoria mínima (fundación anterior a 2010).");
        }
    }
}
