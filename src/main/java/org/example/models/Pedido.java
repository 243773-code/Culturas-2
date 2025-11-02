package org.example.models;

import java.sql.Timestamp;

public class Pedido {
    private Long id;
    private Long usuarioId;
    private Long metodoPagoId;
    private Double total;
    private String estado;
    private Timestamp creadoEn;
    private Timestamp actualizadoEn;

    public Pedido() {}

    public Pedido(Long id, Long usuarioId, Long metodoPagoId, Double total,
                  String estado, Timestamp creadoEn, Timestamp actualizadoEn) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.metodoPagoId = metodoPagoId;
        this.total = total;
        this.estado = estado;
        this.creadoEn = creadoEn;
        this.actualizadoEn = actualizadoEn;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getMetodoPagoId() { return metodoPagoId; }
    public void setMetodoPagoId(Long metodoPagoId) { this.metodoPagoId = metodoPagoId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Timestamp getCreadoEn() { return creadoEn; }
    public void setCreadoEn(Timestamp creadoEn) { this.creadoEn = creadoEn; }

    public Timestamp getActualizadoEn() { return actualizadoEn; }
    public void setActualizadoEn(Timestamp actualizadoEn) { this.actualizadoEn = actualizadoEn; }
}