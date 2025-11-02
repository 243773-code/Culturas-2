package org.example.repositories;

import org.example.models.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private final Connection connection;

    public UsuarioRepository(Connection connection) {
        this.connection = connection;
    }

    public Usuario findById(Long id) {
        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM usuario WHERE id = ?");
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapUsuario(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Usuario> findAll() {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usuario");
            while (rs.next()) {
                usuarios.add(mapUsuario(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    public void save(Usuario usuario) {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "INSERT INTO usuario (nombre, apellido, correo, contrasena, telefono, direccion, ciudad, pais, codigoPostal, rol, estado, creadoEn, actualizadoEn) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApellido());
            stmt.setString(3, usuario.getCorreo());
            stmt.setString(4, usuario.getContrasena());
            stmt.setString(5, usuario.getTelefono());
            stmt.setString(6, usuario.getDireccion());
            stmt.setString(7, usuario.getCiudad());
            stmt.setString(8, usuario.getPais());
            stmt.setString(9, usuario.getCodigoPostal());
            stmt.setString(10, usuario.getRol());
            stmt.setBoolean(11, usuario.getEstado());
            stmt.setTimestamp(12, usuario.getCreadoEn());
            stmt.setTimestamp(13, usuario.getActualizadoEn());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Usuario mapUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getLong("id"));
        u.setNombre(rs.getString("nombre"));
        u.setApellido(rs.getString("apellido"));
        u.setCorreo(rs.getString("correo"));
        u.setContrasena(rs.getString("contrasena"));
        u.setTelefono(rs.getString("telefono"));
        u.setDireccion(rs.getString("direccion"));
        u.setCiudad(rs.getString("ciudad"));
        u.setPais(rs.getString("pais"));
        u.setCodigoPostal(rs.getString("codigoPostal"));
        u.setRol(rs.getString("rol"));
        u.setEstado(rs.getBoolean("estado"));
        u.setCreadoEn(rs.getTimestamp("creadoEn"));
        u.setActualizadoEn(rs.getTimestamp("actualizadoEn"));
        return u;
    }
}