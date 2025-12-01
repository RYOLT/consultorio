package com.consultorio;

import com.consultorio.horarios.HorarioMedico;
import com.consultorio.horarios.ui.GestionHorariosMedicos;
import com.consultorio.medicos.Medicos;
import com.consultorio.medicos.ui.GestionMedicos;
import com.consultorio.pacientes.Paciente;
import com.consultorio.pacientes.ui.GestionPacientes;
import com.consultorio.visitas.Visita;
import com.consultorio.visitas.ui.GestionVisitas;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Menú Principal - Consultorio");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10)); // 4 botones verticales con espacio

        JButton btnHorarioMedico = new JButton("HorarioMedico");
        JButton btnMedicos = new JButton("Médicos");
        JButton btnPaciente = new JButton("Paciente");
        JButton btnVisita = new JButton("Visita");

        // Abrir ventanas al hacer click
        btnPaciente.addActionListener(e -> new GestionPacientes().setVisible(true));
        btnMedicos.addActionListener(e -> new GestionMedicos().setVisible(true));
        btnVisita.addActionListener(e ->new GestionVisitas().setVisible(true));
        btnHorarioMedico.addActionListener(e -> new GestionHorariosMedicos().setVisible(true));

        add(btnHorarioMedico);
        add(btnMedicos);
        add(btnPaciente);
        add(btnVisita);
    }

    // Método para abrir cualquier ventana JFrame
    private void abrirVentana(JFrame ventana) {
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setSize(400, 300);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}