package org.example.models;

import java.sql.Timestamp;

public class Envio {
    private Long id;
    private Long pedidoId;
    private String estado; // Ej: PENDIENTE, EN CAMINO, ENTREGADO
    private String direccionEntrega;
    private Timestamp fechaEnvio;
    private Timestamp fechaEntrega;
    private String transportista;
    private String numeroGuia;

    public Envio() {}

    public Envio(Long id, Long pedidoId, String estado, String direccionEntrega,
                 Timestamp fechaEnvio, Timestamp fechaEntrega,
                 String transportista, String numeroGuia) {
        this.id = id;
        this.pedidoId = pedidoId;
        this.estado = estado;
        this.direccionEntrega = direccionEntrega;
        this.fechaEnvio = fechaEnvio;
        this.fechaEntrega = fechaEntrega;
        this.transportista = transportista;
        this.numeroGuia = numeroGuia;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDireccionEntrega() { return direccionEntrega; }
    public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

    public Timestamp getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(Timestamp fechaEnvio) { this.fechaEnvio = fechaEnvio; }

    public Timestamp getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Timestamp fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    public String getTransportista() { return transportista; }
    public void setTransportista(String transportista) { this.transportista = transportista; }

    public String getNumeroGuia() { return numeroGuia; }
    public void setNumeroGuia(String numeroGuia) { this.numeroGuia = numeroGuia; }
}