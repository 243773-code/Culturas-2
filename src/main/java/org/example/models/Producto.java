package org.example.models;

import java.sql.Timestamp;

public class Producto {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long categoriaId;
    private String sku;
    private Double precio;
    private Integer stock;
    private Boolean activo;
    private Timestamp creadoEn;
    private Long creadoPor;

    public Producto() {}

    public Producto(Long id, String nombre, String descripcion, Long categoriaId, String sku,
                    Double precio, Integer stock, Boolean activo, Timestamp creadoEn, Long creadoPor) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoriaId = categoriaId;
        this.sku = sku;
        this.precio = precio;
        this.stock = stock;
        this.activo = activo;
        this.creadoEn = creadoEn;
        this.creadoPor = creadoPor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public Timestamp getCreadoEn() { return creadoEn; }
    public void setCreadoEn(Timestamp creadoEn) { this.creadoEn = creadoEn; }

    public Long getCreadoPor() { return creadoPor; }
    public void setCreadoPor(Long creadoPor) { this.creadoPor = creadoPor; }
}