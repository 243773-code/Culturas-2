package org.example.models;

import java.sql.Timestamp;

public class Inventario {
    private Long id;
    private Long productoId;
    private Integer cantidadDisponible;
    private Integer cantidadReservada;
    private Timestamp actualizadoEn;

    public Inventario() {}

    public Inventario(Long id, Long productoId, Integer cantidadDisponible,
                      Integer cantidadReservada, Timestamp actualizadoEn) {
        this.id = id;
        this.productoId = productoId;
        this.cantidadDisponible = cantidadDisponible;
        this.cantidadReservada = cantidadReservada;
        this.actualizadoEn = actualizadoEn;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(Integer cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public Integer getCantidadReservada() { return cantidadReservada; }
    public void setCantidadReservada(Integer cantidadReservada) { this.cantidadReservada = cantidadReservada; }

    public Timestamp getActualizadoEn() { return actualizadoEn; }
    public void setActualizadoEn(Timestamp actualizadoEn) { this.actualizadoEn = actualizadoEn; }
}
