package com.consultorio.horarios;

import java.time.LocalTime;

public class HorarioMedico {
    private int idHorario;
    private int idMedico;
    private String nombreMedico; // Para mostrar en la tabla
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    // Constructor vacío
    public HorarioMedico() {
    }

    // Constructor sin ID (para insertar)
    public HorarioMedico(int idMedico, String diaSemana, LocalTime horaInicio, LocalTime horaFin) {
        this.idMedico = idMedico;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // Constructor completo (para actualizar o listar)
    public HorarioMedico(int idHorario, int idMedico, String diaSemana, LocalTime horaInicio, LocalTime horaFin) {
        this.idHorario = idHorario;
        this.idMedico = idMedico;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // Constructor con nombre del médico (para mostrar)
    public HorarioMedico(int idHorario, int idMedico, String nombreMedico, String diaSemana,
                         LocalTime horaInicio, LocalTime horaFin) {
        this.idHorario = idHorario;
        this.idMedico = idMedico;
        this.nombreMedico = nombreMedico;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // Getters y Setters
    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getNombreMedico() {
        return nombreMedico;
    }

    public void setNombreMedico(String nombreMedico) {
        this.nombreMedico = nombreMedico;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    // Método para capitalizar el día
    public String getDiaFormateado() {
        if (diaSemana == null || diaSemana.isEmpty()) return "";
        return diaSemana.substring(0, 1).toUpperCase() + diaSemana.substring(1);
    }

    @Override
    public String toString() {
        return "HorarioMedico{" +
                "idHorario=" + idHorario +
                ", idMedico=" + idMedico +
                ", nombreMedico='" + nombreMedico + '\'' +
                ", diaSemana='" + diaSemana + '\'' +
                ", horaInicio=" + horaInicio +
                ", horaFin=" + horaFin +
                '}';
    }
}