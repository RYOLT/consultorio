package com.consultorio.pacientes.dao;

import com.consultorio.db.Conexion;
import com.consultorio.pacientes.Paciente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // Insertar nuevo paciente
    public boolean agregarPaciente(Paciente paciente) {
        String sql = "INSERT INTO Pacientes (nombre, telefono, correo, fecha_registro) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, paciente.getNombre());
            stmt.setString(2, paciente.getTelefono());
            stmt.setString(3, paciente.getCorreo());
            stmt.setDate(4, paciente.getFechaRegistro());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    paciente.setIdPaciente(rs.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Actualizar paciente existente
    public boolean actualizarPaciente(Paciente paciente) {
        String sql = "UPDATE Pacientes SET nombre = ?, telefono = ?, correo = ? WHERE id_paciente = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paciente.getNombre());
            stmt.setString(2, paciente.getTelefono());
            stmt.setString(3, paciente.getCorreo());
            stmt.setInt(4, paciente.getIdPaciente());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Listar todos los pacientes
    public List<Paciente> obtenerTodos() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pacientes ORDER BY nombre";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Paciente p = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getDate("fecha_registro")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener paciente por ID
    public Paciente obtenerPorId(int id) {
        String sql = "SELECT * FROM Pacientes WHERE id_paciente = ?";
        Paciente paciente = null;

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                paciente = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getDate("fecha_registro")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return paciente;
    }

    // Buscar pacientes por nombre, teléfono o correo
    public List<Paciente> buscar(String texto) {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pacientes WHERE nombre LIKE ? OR telefono LIKE ? OR correo LIKE ? ORDER BY nombre";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String patron = "%" + texto + "%";
            stmt.setString(1, patron);
            stmt.setString(2, patron);
            stmt.setString(3, patron);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Paciente p = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getDate("fecha_registro")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Eliminar paciente por ID
    public boolean eliminarPaciente(int id) {
        String sql = "DELETE FROM Pacientes WHERE id_paciente = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Verificar si existe un paciente por ID
    public boolean existePaciente(int id) {
        String sql = "SELECT COUNT(*) FROM Pacientes WHERE id_paciente = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Contar pacientes
    public int contarPacientes() {
        String sql = "SELECT COUNT(*) FROM Pacientes";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}