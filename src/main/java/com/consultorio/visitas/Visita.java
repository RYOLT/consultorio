package com.consultorio.visitas;

import java.sql.Timestamp;

public class Visita {
    private int idVisita;
    private int idPaciente;
    private int idMedico;
    private String nombrePaciente;  // Para mostrar en la tabla
    private String nombreMedico;     // Para mostrar en la tabla
    private Timestamp fechaHora;
    private String motivo;
    private String diagnostico;
    private String tratamiento;
    private String estado;  // 'programada', 'en_consulta', 'completada', 'cancelada'
    private String notas;

    // Constructor vacío
    public Visita() {
    }

    // Constructor sin ID (para insertar)
    public Visita(int idPaciente, int idMedico, Timestamp fechaHora, String motivo,
                  String diagnostico, String tratamiento, String estado, String notas) {
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.estado = estado;
        this.notas = notas;
    }

    // Constructor completo (para actualizar o listar)
    public Visita(int idVisita, int idPaciente, int idMedico, Timestamp fechaHora,
                  String motivo, String diagnostico, String tratamiento, String estado, String notas) {
        this.idVisita = idVisita;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.estado = estado;
        this.notas = notas;
    }

    // Constructor con nombres (para mostrar)
    public Visita(int idVisita, int idPaciente, int idMedico, String nombrePaciente,
                  String nombreMedico, Timestamp fechaHora, String motivo, String diagnostico,
                  String tratamiento, String estado, String notas) {
        this.idVisita = idVisita;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.nombrePaciente = nombrePaciente;
        this.nombreMedico = nombreMedico;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.estado = estado;
        this.notas = notas;
    }

    // Getters y Setters
    public int getIdVisita() {
        return idVisita;
    }

    public void setIdVisita(int idVisita) {
        this.idVisita = idVisita;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getNombreMedico() {
        return nombreMedico;
    }

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public Timestamp getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Timestamp fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    // Método para obtener estado formateado
    public String getEstadoFormateado() {
        if (estado == null || estado.isEmpty()) return "";
        return estado.substring(0, 1).toUpperCase() + estado.substring(1).replace("_", " ");
    }

    @Override
    public String toString() {
        return "Visita{" +
                "idVisita=" + idVisita +
                ", idPaciente=" + idPaciente +
                ", idMedico=" + idMedico +
                ", nombrePaciente='" + nombrePaciente + '\'' +
                ", nombreMedico='" + nombreMedico + '\'' +
                ", fechaHora=" + fechaHora +
                ", motivo='" + motivo + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}