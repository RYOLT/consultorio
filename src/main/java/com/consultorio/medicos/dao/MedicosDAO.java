package com.consultorio.medicos.dao;

import com.consultorio.db.Conexion;
import com.consultorio.medicos.Medicos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicosDAO {

    // Insertar nuevo médico
    public boolean agregarMedico(Medicos medico) {
        String sql = "INSERT INTO medicos (nombre, especialidad, telefono) VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.setString(3, medico.getTelefono());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    medico.setIdMedico(rs.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Actualizar médico existente
    public boolean actualizarMedico(Medicos medico) {
        String sql = "UPDATE medicos SET nombre = ?, especialidad = ?, telefono = ? WHERE id_medico = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.setString(3, medico.getTelefono());
            stmt.setInt(4, medico.getIdMedico());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Listar todos los médicos
    public List<Medicos> obtenerTodos() {
        List<Medicos> lista = new ArrayList<>();
        String sql = "SELECT * FROM medicos ORDER BY nombre";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Medicos m = new Medicos(
                        rs.getInt("id_medico"),
                        rs.getString("nombre"),
                        rs.getString("especialidad"),
                        rs.getString("telefono")
                );
                lista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar médico por ID
    public Medicos obtenerPorId(int id) {
        String sql = "SELECT * FROM medicos WHERE id_medico = ?";
        Medicos medico = null;

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                medico = new Medicos(
                        rs.getInt("id_medico"),
                        rs.getString("nombre"),
                        rs.getString("especialidad"),
                        rs.getString("telefono")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return medico;
    }

    // Buscar médicos por nombre o especialidad
    public List<Medicos> buscar(String texto) {
        List<Medicos> lista = new ArrayList<>();
        String sql = "SELECT * FROM medicos WHERE nombre LIKE ? OR especialidad LIKE ? ORDER BY nombre";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String patron = "%" + texto + "%";
            stmt.setString(1, patron);
            stmt.setString(2, patron);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medicos m = new Medicos(
                        rs.getInt("id_medico"),
                        rs.getString("nombre"),
                        rs.getString("especialidad"),
                        rs.getString("telefono")
                );
                lista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Eliminar médico por ID
    public boolean eliminarMedico(int id) {
        String sql = "DELETE FROM medicos WHERE id_medico = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Verificar si existe un médico por ID
    public boolean existeMedico(int id) {
        String sql = "SELECT COUNT(*) FROM medicos WHERE id_medico = ?";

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

    // Obtener total de médicos
    public int contarMedicos() {
        String sql = "SELECT COUNT(*) FROM medicos";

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