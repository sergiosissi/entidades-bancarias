package com.banco.microservicio;

import com.banco.microservicio.model.Banco;
import com.banco.microservicio.model.TipoClasificacion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.hasSize;

@SpringBootTest
@AutoConfigureMockMvc
public class BancoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreacionYDuplicidadDeBanco() throws Exception {

        // --- 1. CREAR Banco (POST) ---
        Banco banco1 = new Banco("Banco Solido S.A.", "Chile", "SOLO-CL-01", 1995, TipoClasificacion.COMERCIAL);

        String contenidoBanco1 = mockMvc.perform(MockMvcRequestBuilders.post("/api/bancos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(banco1)))
                .andExpect(status().isCreated()) // Espera HTTP 201 (Creación exitosa)
                .andExpect(jsonPath("$.nombre", is("Banco Solido S.A.")))
                .andExpect(jsonPath("$.codigoSwift", is("SOLO-CL-01")))
                .andReturn().getResponse().getContentAsString();

        // --- 2. INTENTAR CREAR DUPLICADO (POST) ---
        Banco banco2Duplicado = new Banco("Banco Falso Ltda.", "Peru", "SOLO-CL-01", 2020, TipoClasificacion.INVERSION);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/bancos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(banco2Duplicado)))
                .andExpect(status().isConflict()) // Espera HTTP 409 CONFLICT
                .andExpect(jsonPath("$.error", is("Conflicto de Datos")))
                .andExpect(jsonPath("$.mensaje", is("El código SWIFT ya existe: SOLO-CL-01")));

        // --- 3. CONSULTAR AUTOCONSUMO (GET /consulta-interna) ---
        mockMvc.perform(MockMvcRequestBuilders.get("/api/bancos/consulta-interna")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1))); // Solo 1 banco debe estar en la DB
    }
}
