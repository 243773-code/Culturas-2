package org.example.repositories;

import org.example.models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {
    private final Connection connection;

    public ProductoRepository(Connection connection) {
        this.connection = connection;
    }

    public Producto findById(Long id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM producto WHERE id = ?");
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapProducto(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Producto> findAll() {
        List<Producto> productos = new ArrayList<>();
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM producto");
            while (rs.next()) {
                productos.add(mapProducto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    public void save(Producto producto) {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "INSERT INTO producto (nombre, descripcion, categoriaId, sku, precio, stock, activo, creadoEn, creadoPor) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            stmt.setString(1, producto.getNombre());
            stmt.setString(2, producto.getDescripcion());
            stmt.setLong(3, producto.getCategoriaId());
            stmt.setString(4, producto.getSku());
            stmt.setDouble(5, producto.getPrecio());
            stmt.setInt(6, producto.getStock());
            stmt.setBoolean(7, producto.getActivo());
            stmt.setTimestamp(8, producto.getCreadoEn());
            stmt.setLong(9, producto.getCreadoPor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Producto mapProducto(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getLong("categoriaId"),
                rs.getString("sku"),
                rs.getDouble("precio"),
                rs.getInt("stock"),
                rs.getBoolean("activo"),
                rs.getTimestamp("creadoEn"),
                rs.getLong("creadoPor")
        );
    }
}