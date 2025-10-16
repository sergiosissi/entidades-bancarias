package com.banco.microservicio.service.strategy;

import com.banco.microservicio.model.Banco;
import org.springframework.stereotype.Component;

@Component
public class BancoCooperativoStrategy implements ClasificacionStrategy {

    @Override
    public String getDescripcion() {
        return "Banco Cooperativo: Orientado a los socios, con foco en el desarrollo social y comunitario.";
    }

    @Override
    public void aplicarReglasDeCreacion(Banco banco) {
        // Regla: Los cooperativos suelen tener nombres que reflejan su naturaleza.
        if (!banco.getNombre().toLowerCase().contains("coop") && !banco.getNombre().toLowerCase().contains("mutual")) {
            System.out.println("REGLA COOPERATIVO: El nombre no refleja claramente una entidad cooperativa o mutual.");
        }

        // Regla: Suelen operar a nivel local/nacional.
        if (banco.getPais().equals("Global")) {
            throw new IllegalArgumentException("Los bancos cooperativos deben tener un alcance limitado a un país o región.");
        }
    }
}
