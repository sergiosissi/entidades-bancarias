package com.banco.microservicio.model;

import jakarta.persistence.*;

@Entity
@Table(name = "banco")
public class Banco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String pais;

    @Column(unique = true, nullable = false)
    private String codigoSwift;

    private Integer anioFundacion;

    @Enumerated(EnumType.STRING)
    private TipoClasificacion clasificacion; // Enum para el Patrón Strategy

    public Banco() {}

    public Banco(String nombre, String pais, String codigoSwift, Integer anioFundacion, TipoClasificacion clasificacion) {
        this.nombre = nombre;
        this.pais = pais;
        this.codigoSwift = codigoSwift;
        this.anioFundacion = anioFundacion;
        this.clasificacion = clasificacion;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getCodigoSwift() { return codigoSwift; }
    public void setCodigoSwift(String codigoSwift) { this.codigoSwift = codigoSwift; }
    public Integer getAnioFundacion() { return anioFundacion; }
    public void setAnioFundacion(Integer anioFundacion) { this.anioFundacion = anioFundacion; }
    public TipoClasificacion getClasificacion() { return clasificacion; }
    public void setClasificacion(TipoClasificacion clasificacion) { this.clasificacion = clasificacion; }
}
