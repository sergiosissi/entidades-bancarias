package com.banco.microservicio.service;

import com.banco.microservicio.model.Banco;
import com.banco.microservicio.model.TipoClasificacion;
import com.banco.microservicio.repository.BancoRepository;
import com.banco.microservicio.exception.BancoDuplicadoException;
import com.banco.microservicio.exception.ResourceNotFoundException;
import com.banco.microservicio.service.strategy.ClasificacionStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BancoService {

    private final BancoRepository bancoRepository;
    private final Map<TipoClasificacion, ClasificacionStrategy> strategies;

    @Autowired
    public BancoService(BancoRepository bancoRepository,
                        Map<TipoClasificacion, ClasificacionStrategy> strategies) {
        this.bancoRepository = bancoRepository;
        this.strategies = strategies;
    }

    // --- CRUD Altas (Creación con manejo de duplicidad) ---
    public Banco crearBanco(Banco banco) {
        // 1. Manejo de Duplicidad: Validar si el codigoSwift ya existe
        if (bancoRepository.findByCodigoSwift(banco.getCodigoSwift()).isPresent()) {
            throw new BancoDuplicadoException("El código SWIFT ya existe: " + banco.getCodigoSwift());
        }

        // 2. Aplicar Patrón Strategy
        ClasificacionStrategy strategy = strategies.get(banco.getClasificacion());
        if (strategy != null) {
            strategy.aplicarReglasDeCreacion(banco);
        }

        return bancoRepository.save(banco);
    }

    // --- CRUD Consultas ---
    public List<Banco> buscarTodos() {
        return bancoRepository.findAll();
    }

    public Banco buscarPorId(Long id) {
        return bancoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Banco no encontrado con ID: " + id));
    }

    // --- CRUD Modificaciones ---
    public Banco actualizarBanco(Long id, Banco detallesBanco) {
        Banco banco = buscarPorId(id); // Arroja 404 si no existe

        // Manejo de Duplicidad en UPDATE:
        // Verifica si el nuevo SWIFT ya existe en otro banco (que no sea el actual)
        if (!banco.getCodigoSwift().equals(detallesBanco.getCodigoSwift()) &&
                bancoRepository.findByCodigoSwift(detallesBanco.getCodigoSwift()).isPresent()) {
            throw new BancoDuplicadoException("El nuevo código SWIFT ya pertenece a otro banco: " + detallesBanco.getCodigoSwift());
        }

        banco.setNombre(detallesBanco.getNombre());
        banco.setPais(detallesBanco.getPais());
        banco.setCodigoSwift(detallesBanco.getCodigoSwift());
        banco.setAnioFundacion(detallesBanco.getAnioFundacion());
        banco.setClasificacion(detallesBanco.getClasificacion());

        return bancoRepository.save(banco);
    }

    // --- CRUD Bajas ---
    public void eliminarBanco(Long id) {
        if (!bancoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Banco no encontrado para eliminar con ID: " + id);
        }
        bancoRepository.deleteById(id);
    }

    // --- Lógica de Autoconsumo ---
    public List<Banco> consultaInterna() {
        System.out.println("--- Ejecutando lógica de autoconsumo: Llamando a buscarTodos() internamente ---");
        // Simulación de la llamada a su propio endpoint
        return buscarTodos();
    }
}
