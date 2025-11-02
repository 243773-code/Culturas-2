package org.example.repositories;

import org.example.models.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {
    private final Connection connection;

    public PedidoRepository(Connection connection) {
        this.connection = connection;
    }

    public Pedido findById(Long id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM pedido WHERE id = ?");
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapPedido(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pedido> findAll() {
        List<Pedido> pedidos = new ArrayList<>();
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM pedido");
            while (rs.next()) {
                pedidos.add(mapPedido(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    public void save(Pedido pedido) {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "INSERT INTO pedido (usuarioId, metodoPagoId, total, estado, creadoEn, actualizadoEn) VALUES (?, ?, ?, ?, ?, ?)"
            );
            stmt.setLong(1, pedido.getUsuarioId());
            stmt.setLong(2, pedido.getMetodoPagoId());
            stmt.setDouble(3, pedido.getTotal());
            stmt.setString(4, pedido.getEstado());
            stmt.setTimestamp(5, pedido.getCreadoEn());
            stmt.setTimestamp(6, pedido.getActualizadoEn());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Pedido mapPedido(ResultSet rs) throws SQLException {
        return new Pedido(
                rs.getLong("id"),
                rs.getLong("usuarioId"),
                rs.getLong("metodoPagoId"),
                rs.getDouble("total"),
                rs.getString("estado"),
                rs.getTimestamp("creadoEn"),
                rs.getTimestamp("actualizadoEn")
        );
    }
}