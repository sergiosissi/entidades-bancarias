package com.banco.microservicio.service.strategy;

import com.banco.microservicio.model.Banco;
import org.springframework.stereotype.Component;

@Component
public class BancoComercialStrategy implements ClasificacionStrategy {

    @Override
    public String getDescripcion() {
        return "Banco Comercial: Orientado a créditos y depósitos masivos.";
    }

    @Override
    public void aplicarReglasDeCreacion(Banco banco) {
        // Ejemplo de Regla de negocio: Validar antigüedad
        if (banco.getAnioFundacion() > 2000) {
            System.out.println("ADVERTENCIA: Banco Comercial de fundación reciente (post 2000).");
        }
    }
}

