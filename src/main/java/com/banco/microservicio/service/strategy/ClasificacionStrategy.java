package com.banco.microservicio.service.strategy;

import com.banco.microservicio.model.Banco;

public interface ClasificacionStrategy {

    String getDescripcion();
    void aplicarReglasDeCreacion(Banco banco);
}
