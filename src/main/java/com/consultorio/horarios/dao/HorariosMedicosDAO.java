package com.consultorio.horarios.dao;

import com.consultorio.db.Conexion;
import com.consultorio.horarios.HorarioMedico;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class HorariosMedicosDAO {

    // Insertar nuevo horario
    public boolean agregarHorario(HorarioMedico horario) {
        String sql = "INSERT INTO HorariosMedicos (id_medico, dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, horario.getIdMedico());
            stmt.setString(2, horario.getDiaSemana().toLowerCase());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFin()));

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    horario.setIdHorario(rs.getInt(1));
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Actualizar horario existente
    public boolean actualizarHorario(HorarioMedico horario) {
        String sql = "UPDATE HorariosMedicos SET id_medico = ?, dia_semana = ?, hora_inicio = ?, hora_fin = ? WHERE id_horario = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, horario.getIdMedico());
            stmt.setString(2, horario.getDiaSemana().toLowerCase());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFin()));
            stmt.setInt(5, horario.getIdHorario());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Listar todos los horarios con información del médico
    public List<HorarioMedico> obtenerTodos() {
        List<HorarioMedico> lista = new ArrayList<>();
        String sql = "SELECT h.id_horario, h.id_medico, m.nombre as nombre_medico, " +
                "h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM HorariosMedicos h " +
                "INNER JOIN Medicos m ON h.id_medico = m.id_medico " +
                "ORDER BY m.nombre, FIELD(h.dia_semana, 'lunes', 'martes', 'miercoles', 'jueves', 'viernes', 'sabado', 'domingo'), h.hora_inicio";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                HorarioMedico h = new HorarioMedico(
                        rs.getInt("id_horario"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_medico"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                );
                lista.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener horarios por médico
    public List<HorarioMedico> obtenerPorMedico(int idMedico) {
        List<HorarioMedico> lista = new ArrayList<>();
        String sql = "SELECT h.id_horario, h.id_medico, m.nombre as nombre_medico, " +
                "h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM HorariosMedicos h " +
                "INNER JOIN Medicos m ON h.id_medico = m.id_medico " +
                "WHERE h.id_medico = ? " +
                "ORDER BY FIELD(h.dia_semana, 'lunes', 'martes', 'miercoles', 'jueves', 'viernes', 'sabado', 'domingo'), h.hora_inicio";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMedico);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HorarioMedico h = new HorarioMedico(
                        rs.getInt("id_horario"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_medico"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                );
                lista.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener horarios por día
    public List<HorarioMedico> obtenerPorDia(String diaSemana) {
        List<HorarioMedico> lista = new ArrayList<>();
        String sql = "SELECT h.id_horario, h.id_medico, m.nombre as nombre_medico, " +
                "h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM HorariosMedicos h " +
                "INNER JOIN Medicos m ON h.id_medico = m.id_medico " +
                "WHERE h.dia_semana = ? " +
                "ORDER BY m.nombre, h.hora_inicio";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, diaSemana.toLowerCase());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HorarioMedico h = new HorarioMedico(
                        rs.getInt("id_horario"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_medico"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                );
                lista.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar horarios por nombre de médico
    public List<HorarioMedico> buscarPorMedico(String nombreMedico) {
        List<HorarioMedico> lista = new ArrayList<>();
        String sql = "SELECT h.id_horario, h.id_medico, m.nombre as nombre_medico, " +
                "h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM HorariosMedicos h " +
                "INNER JOIN Medicos m ON h.id_medico = m.id_medico " +
                "WHERE m.nombre LIKE ? " +
                "ORDER BY m.nombre, FIELD(h.dia_semana, 'lunes', 'martes', 'miercoles', 'jueves', 'viernes', 'sabado', 'domingo'), h.hora_inicio";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nombreMedico + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                HorarioMedico h = new HorarioMedico(
                        rs.getInt("id_horario"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_medico"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                );
                lista.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Obtener horario por ID
    public HorarioMedico obtenerPorId(int idHorario) {
        String sql = "SELECT h.id_horario, h.id_medico, m.nombre as nombre_medico, " +
                "h.dia_semana, h.hora_inicio, h.hora_fin " +
                "FROM HorariosMedicos h " +
                "INNER JOIN Medicos m ON h.id_medico = m.id_medico " +
                "WHERE h.id_horario = ?";
        HorarioMedico horario = null;

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idHorario);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                horario = new HorarioMedico(
                        rs.getInt("id_horario"),
                        rs.getInt("id_medico"),
                        rs.getString("nombre_medico"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return horario;
    }

    // Eliminar horario por ID
    public boolean eliminarHorario(int idHorario) {
        String sql = "DELETE FROM HorariosMedicos WHERE id_horario = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idHorario);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Eliminar todos los horarios de un médico
    public boolean eliminarPorMedico(int idMedico) {
        String sql = "DELETE FROM HorariosMedicos WHERE id_medico = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMedico);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Verificar si existe conflicto de horarios
    public boolean existeConflicto(int idMedico, String diaSemana, LocalTime horaInicio, LocalTime horaFin, int idHorarioActual) {
        String sql = "SELECT COUNT(*) FROM HorariosMedicos " +
                "WHERE id_medico = ? AND dia_semana = ? " +
                "AND id_horario != ? " +
                "AND ((hora_inicio <= ? AND hora_fin > ?) OR (hora_inicio < ? AND hora_fin >= ?) OR (hora_inicio >= ? AND hora_fin <= ?))";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idMedico);
            stmt.setString(2, diaSemana.toLowerCase());
            stmt.setInt(3, idHorarioActual);
            stmt.setTime(4, Time.valueOf(horaInicio));
            stmt.setTime(5, Time.valueOf(horaInicio));
            stmt.setTime(6, Time.valueOf(horaFin));
            stmt.setTime(7, Time.valueOf(horaFin));
            stmt.setTime(8, Time.valueOf(horaInicio));
            stmt.setTime(9, Time.valueOf(horaFin));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Contar horarios
    public int contarHorarios() {
        String sql = "SELECT COUNT(*) FROM HorariosMedicos";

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