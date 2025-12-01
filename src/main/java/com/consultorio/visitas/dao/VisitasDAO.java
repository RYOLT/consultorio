package com.consultorio.visitas.dao;

import com.consultorio.db.Conexion;
import com.consultorio.visitas.Visita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitasDAO {

    // Insertar nueva visita
    public boolean agregarVisita(Visita visita) {
        String sql = "INSERT INTO Visitas (id_paciente, id_medico, fecha_hora, motivo, diagnostico, tratamiento, estado, notas) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, visita.getIdPaciente());
            stmt.setInt(2, visita.getIdMedico());
            stmt.setTimestamp(3, visita.getFechaHora());
            stmt.setString(4, visita.getMotivo());
            stmt.setString(5, visita.getDiagnostico());
            stmt.setString(6, visita.getTratamiento());
            stmt.setString(7, visita.getEstado());
            stmt.setString(8, visita.getNotas());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    visita.setIdVisita(rs.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Actualizar visita existente
    public boolean actualizarVisita(Visita visita) {
        String sql = "UPDATE Visitas SET id_paciente = ?, id_medico = ?, fecha_hora = ?, motivo = ?, " +
                "diagnostico = ?, tratamiento = ?, estado = ?, notas = ? WHERE id_visita = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, visita.getIdPaciente());
            stmt.setInt(2, visita.getIdMedico());
            stmt.setTimestamp(3, visita.getFechaHora());
            stmt.setString(4, visita.getMotivo());
            stmt.setString(5, visita.getDiagnostico());
            stmt.setString(6, visita.getTratamiento());
            stmt.setString(7, visita.getEstado());
            stmt.setString(8, visita.getNotas());
            stmt.setInt(9, visita.getIdVisita());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Actualizar solo el estado de la visita
    public boolean actualizarEstado(int idVisita, String nuevoEstado) {
        String sql = "UPDATE Visitas SET estado = ? WHERE id_visita = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoEstado);
            stmt.setInt(2, idVisita);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Listar todas las visitas con información de paciente y médico
    public List<Visita> obtenerTodas() {
        List<Visita> lista = new ArrayList<>();
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "ORDER BY v.fecha_hora DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Visita v = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener visitas por paciente
    public List<Visita> obtenerPorPaciente(int idPaciente) {
        List<Visita> lista = new ArrayList<>();
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "WHERE v.id_paciente = ? " +
                "ORDER BY v.fecha_hora DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPaciente);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Visita v = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener visitas por médico
    public List<Visita> obtenerPorMedico(int idMedico) {
        List<Visita> lista = new ArrayList<>();
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "WHERE v.id_medico = ? " +
                "ORDER BY v.fecha_hora DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMedico);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Visita v = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener visitas por estado
    public List<Visita> obtenerPorEstado(String estado) {
        List<Visita> lista = new ArrayList<>();
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "WHERE v.estado = ? " +
                "ORDER BY v.fecha_hora DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.toLowerCase());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Visita v = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar visitas por nombre de paciente o médico
    public List<Visita> buscar(String texto) {
        List<Visita> lista = new ArrayList<>();
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "WHERE p.nombre LIKE ? OR m.nombre LIKE ? " +
                "ORDER BY v.fecha_hora DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String patron = "%" + texto + "%";
            stmt.setString(1, patron);
            stmt.setString(2, patron);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Visita v = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
                lista.add(v);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener visita por ID
    public Visita obtenerPorId(int idVisita) {
        String sql = "SELECT v.id_visita, v.id_paciente, v.id_medico, " +
                "p.nombre as nombre_paciente, m.nombre as nombre_medico, " +
                "v.fecha_hora, v.motivo, v.diagnostico, v.tratamiento, v.estado, v.notas " +
                "FROM Visitas v " +
                "INNER JOIN Pacientes p ON v.id_paciente = p.id_paciente " +
                "INNER JOIN Medicos m ON v.id_medico = m.id_medico " +
                "WHERE v.id_visita = ?";
        Visita visita = null;

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVisita);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                visita = new Visita(
                        rs.getInt("id_visita"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_paciente"),
                        rs.getString("nombre_medico"),
                        rs.getTimestamp("fecha_hora"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("estado"),
                        rs.getString("notas")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return visita;
    }

    // Eliminar visita por ID
    public boolean eliminarVisita(int idVisita) {
        String sql = "DELETE FROM Visitas WHERE id_visita = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVisita);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Contar visitas
    public int contarVisitas() {
        String sql = "SELECT COUNT(*) FROM Visitas";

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

    // Contar visitas por estado
    public int contarPorEstado(String estado) {
        String sql = "SELECT COUNT(*) FROM Visitas WHERE estado = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.toLowerCase());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}