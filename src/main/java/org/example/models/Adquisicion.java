package org.example.models;

import java.sql.Timestamp;

public class Adquisicion {
    private Long id;
    private Long proveedorId;
    private Long productoId;
    private Integer cantidad;
    private Double precioUnitario;
    private Timestamp fechaAdquisicion;
    private Long registradoPor;

    public Adquisicion() {}

    public Adquisicion(Long id, Long proveedorId, Long productoId, Integer cantidad,
                       Double precioUnitario, Timestamp fechaAdquisicion, Long registradoPor) {
        this.id = id;
        this.proveedorId = proveedorId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.fechaAdquisicion = fechaAdquisicion;
        this.registradoPor = registradoPor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProveedorId() { return proveedorId; }
    public void setProveedorId(Long proveedorId) { this.proveedorId = proveedorId; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public Double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Double precioUnitario) { this.precioUnitario = precioUnitario; }

    public Timestamp getFechaAdquisicion() { return fechaAdquisicion; }
    public void setFechaAdquisicion(Timestamp fechaAdquisicion) { this.fechaAdquisicion = fechaAdquisicion; }

    public Long getRegistradoPor() { return registradoPor; }
    public void setRegistradoPor(Long registradoPor) { this.registradoPor = registradoPor; }
}