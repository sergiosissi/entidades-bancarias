package com.banco.microservicio.controller;

import com.banco.microservicio.model.Banco;
import com.banco.microservicio.service.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bancos")
public class BancoController {

    private final BancoService bancoService;

    @Autowired
    public BancoController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    // POST: Altas
    @PostMapping
    public ResponseEntity<Banco> crearBanco(@RequestBody Banco banco) {
        Banco creado = bancoService.crearBanco(banco);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    // GET: Consultar todos
    @GetMapping
    public ResponseEntity<List<Banco>> obtenerTodosLosBancos() {
        List<Banco> bancos = bancoService.buscarTodos();
        return ResponseEntity.ok(bancos);
    }

    // GET: Consultar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Banco> obtenerBancoPorId(@PathVariable Long id) {
        Banco banco = bancoService.buscarPorId(id);
        return ResponseEntity.ok(banco);
    }

    // PUT: Modificaciones
    @PutMapping("/{id}")
    public ResponseEntity<Banco> actualizarBanco(@PathVariable Long id, @RequestBody Banco detallesBanco) {
        Banco actualizado = bancoService.actualizarBanco(id, detallesBanco);
        return ResponseEntity.ok(actualizado);
    }

    // DELETE: Bajas
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarBanco(@PathVariable Long id) {
        bancoService.eliminarBanco(id);
        return ResponseEntity.noContent().build();
    }

    // --- NUEVO ENDPOINT PARA AUTOCONSUMO ---
    @GetMapping("/consulta-interna")
    public ResponseEntity<List<Banco>> consultaInterna() {
        List<Banco> bancos = bancoService.consultaInterna();
        return ResponseEntity.ok(bancos);
    }
}
