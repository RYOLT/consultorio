package com.consultorio.visitas.ui;

import com.consultorio.visitas.Visita;
import com.consultorio.visitas.dao.VisitasDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GestionVisitas extends JFrame {

    // DAO
    private VisitasDAO dao;

    // Componentes del formulario
    private JTextField txtId;
    private JTextField txtIdPaciente;
    private JTextField txtNombrePaciente;
    private JTextField txtIdMedico;
    private JTextField txtNombreMedico;
    private JTextField txtFechaHora;
    private JTextArea txtMotivo;
    private JTextArea txtDiagnostico;
    private JTextArea txtTratamiento;
    private JTextArea txtNotas;
    private JComboBox<String> cmbEstado;
    private JTextField txtBuscar;

    // Botones
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnBuscar;
    private JButton btnSeleccionarPaciente;
    private JButton btnSeleccionarMedico;

    // Tabla
    private JTable tablaVisitas;
    private DefaultTableModel modeloTabla;

    // Filtros
    private JComboBox<String> cmbFiltroEstado;

    public GestionVisitas() {
        dao = new VisitasDAO();
        inicializarComponentes();
        configurarVentana();
        cargarVisitas();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        // Panel principal con scroll
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        JPanel panelFormulario = crearPanelFormulario();
        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);

        JPanel panelTabla = crearPanelTabla();
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);

        add(panelPrincipal, BorderLayout.CENTER);

        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "Datos de la Visita",
                0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)
        ));
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ID Visita
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID Visita:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(10);
        txtId.setEnabled(false);
        txtId.setBackground(new Color(240, 240, 240));
        panel.add(txtId, gbc);

        // Estado
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 3;
        String[] estados = {"programada", "enprogreso", "completada", "cancelada"};
        cmbEstado = new JComboBox<>(estados);
        panel.add(cmbEstado, gbc);

        // ID Paciente
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("ID Paciente:"), gbc);
        gbc.gridx = 1;
        txtIdPaciente = new JTextField(10);
        panel.add(txtIdPaciente, gbc);

        // Nombre Paciente
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Nombre Paciente:"), gbc);
        gbc.gridx = 3;
        JPanel panelPaciente = new JPanel(new BorderLayout(5, 0));
        panelPaciente.setBackground(Color.WHITE);
        txtNombrePaciente = new JTextField(15);
        btnSeleccionarPaciente = new JButton("...");
        btnSeleccionarPaciente.setPreferredSize(new Dimension(40, 25));
        panelPaciente.add(txtNombrePaciente, BorderLayout.CENTER);
        panelPaciente.add(btnSeleccionarPaciente, BorderLayout.EAST);
        panel.add(panelPaciente, gbc);

        // ID Médico
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("ID Médico:"), gbc);
        gbc.gridx = 1;
        txtIdMedico = new JTextField(10);
        panel.add(txtIdMedico, gbc);

        // Nombre Médico
        gbc.gridx = 2; gbc.gridy = 2;
        panel.add(new JLabel("Nombre Médico:"), gbc);
        gbc.gridx = 3;
        JPanel panelMedico = new JPanel(new BorderLayout(5, 0));
        panelMedico.setBackground(Color.WHITE);
        txtNombreMedico = new JTextField(15);
        btnSeleccionarMedico = new JButton("...");
        btnSeleccionarMedico.setPreferredSize(new Dimension(40, 25));
        panelMedico.add(txtNombreMedico, BorderLayout.CENTER);
        panelMedico.add(btnSeleccionarMedico, BorderLayout.EAST);
        panel.add(panelMedico, gbc);

        // Fecha y Hora
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Fecha y Hora:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtFechaHora = new JTextField(20);
        txtFechaHora.setToolTipText("Formato: yyyy-MM-dd HH:mm (ej: 2024-11-27 14:30)");
        panel.add(txtFechaHora, gbc);

        // Motivo
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        panel.add(new JLabel("Motivo:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtMotivo = new JTextArea(2, 20);
        txtMotivo.setLineWrap(true);
        txtMotivo.setWrapStyleWord(true);
        JScrollPane scrollMotivo = new JScrollPane(txtMotivo);
        panel.add(scrollMotivo, gbc);

        // Diagnóstico
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        panel.add(new JLabel("Diagnóstico:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtDiagnostico = new JTextArea(2, 20);
        txtDiagnostico.setLineWrap(true);
        txtDiagnostico.setWrapStyleWord(true);
        JScrollPane scrollDiagnostico = new JScrollPane(txtDiagnostico);
        panel.add(scrollDiagnostico, gbc);

        // Tratamiento
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 1;
        panel.add(new JLabel("Tratamiento:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtTratamiento = new JTextArea(2, 20);
        txtTratamiento.setLineWrap(true);
        txtTratamiento.setWrapStyleWord(true);
        JScrollPane scrollTratamiento = new JScrollPane(txtTratamiento);
        panel.add(scrollTratamiento, gbc);

        // Notas
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 1;
        panel.add(new JLabel("Notas:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtNotas = new JTextArea(2, 20);
        txtNotas.setLineWrap(true);
        txtNotas.setWrapStyleWord(true);
        JScrollPane scrollNotas = new JScrollPane(txtNotas);
        panel.add(scrollNotas, gbc);

        // Eventos de selección
        btnSeleccionarPaciente.addActionListener(e -> seleccionarPaciente());
        btnSeleccionarMedico.addActionListener(e -> seleccionarMedico());

        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.WHITE);

        // Panel de búsqueda y filtros
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(Color.WHITE);

        panelBusqueda.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(20);
        panelBusqueda.add(txtBuscar);
        btnBuscar = crearBoton("Buscar", new Color(100, 149, 237));
        btnBuscar.setPreferredSize(new Dimension(90, 30));
        panelBusqueda.add(btnBuscar);

        panelBusqueda.add(new JLabel("   Filtrar Estado:"));
        String[] filtros = {"Todas", "programada", "enprogreso", "completada", "cancelada"};
        cmbFiltroEstado = new JComboBox<>(filtros);
        cmbFiltroEstado.addActionListener(e -> filtrarPorEstado());
        panelBusqueda.add(cmbFiltroEstado);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        // Configurar tabla
        String[] columnas = {"ID", "Paciente", "Médico", "Fecha/Hora", "Motivo", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaVisitas = new JTable(modeloTabla);
        tablaVisitas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaVisitas.setRowHeight(25);
        tablaVisitas.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaVisitas.getTableHeader().setBackground(new Color(70, 130, 180));
        tablaVisitas.getTableHeader().setForeground(Color.WHITE);

        // Ajustar ancho de columnas
        tablaVisitas.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaVisitas.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaVisitas.getColumnModel().getColumn(2).setPreferredWidth(150);
        tablaVisitas.getColumnModel().getColumn(3).setPreferredWidth(150);
        tablaVisitas.getColumnModel().getColumn(4).setPreferredWidth(250);
        tablaVisitas.getColumnModel().getColumn(5).setPreferredWidth(100);

        tablaVisitas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarVisita();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaVisitas);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(new Color(245, 245, 245));

        btnNuevo = crearBoton("Nuevo", new Color(34, 139, 34));
        btnGuardar = crearBoton("Guardar", new Color(70, 130, 180));
        btnActualizar = crearBoton("Actualizar", new Color(255, 165, 0));
        btnEliminar = crearBoton("Eliminar", new Color(220, 20, 60));
        btnLimpiar = crearBoton("Limpiar", new Color(128, 128, 128));

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        btnNuevo.addActionListener(e -> nuevaVisita());
        btnGuardar.addActionListener(e -> guardarVisita());
        btnActualizar.addActionListener(e -> actualizarVisita());
        btnEliminar.addActionListener(e -> eliminarVisita());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarVisita());

        return panel;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(110, 35));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(color.darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(color);
            }
        });

        return boton;
    }

    private void configurarVentana() {
        setTitle("Gestión de Visitas Médicas - Sistema Consultorio");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
    }

    // ============ MÉTODOS DE ACCIÓN ============

    private void nuevaVisita() {
        limpiarCampos();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        txtFechaHora.setText(LocalDateTime.now().format(formatter));
        txtIdPaciente.requestFocus();
    }

    private void guardarVisita() {
        if (validarCampos()) {
            try {
                Timestamp fechaHora = Timestamp.valueOf(txtFechaHora.getText() + ":00");

                Visita visita = new Visita(
                        Integer.parseInt(txtIdPaciente.getText().trim()),
                        Integer.parseInt(txtIdMedico.getText().trim()),
                        fechaHora,
                        txtMotivo.getText().trim(),
                        txtDiagnostico.getText().trim(),
                        txtTratamiento.getText().trim(),
                        cmbEstado.getSelectedItem().toString(),
                        txtNotas.getText().trim()
                );

                if (dao.agregarVisita(visita)) {
                    JOptionPane.showMessageDialog(this,
                            "Visita guardada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarVisitas();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al guardar la visita",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarVisita() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una visita de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                Timestamp fechaHora = Timestamp.valueOf(txtFechaHora.getText() + ":00");

                Visita visita = new Visita(
                        Integer.parseInt(txtId.getText()),
                        Integer.parseInt(txtIdPaciente.getText().trim()),
                        Integer.parseInt(txtIdMedico.getText().trim()),
                        fechaHora,
                        txtMotivo.getText().trim(),
                        txtDiagnostico.getText().trim(),
                        txtTratamiento.getText().trim(),
                        cmbEstado.getSelectedItem().toString(),
                        txtNotas.getText().trim()
                );

                if (dao.actualizarVisita(visita)) {
                    JOptionPane.showMessageDialog(this,
                            "Visita actualizada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarVisitas();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al actualizar la visita",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarVisita() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una visita de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar esta visita?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(txtId.getText());

                if (dao.eliminarVisita(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Visita eliminada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarVisitas();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al eliminar la visita",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscarVisita() {
        String textoBusqueda = txtBuscar.getText().trim();

        modeloTabla.setRowCount(0);

        try {
            List<Visita> visitas;

            if (textoBusqueda.isEmpty()) {
                visitas = dao.obtenerTodas();
            } else {
                visitas = dao.buscar(textoBusqueda);
            }

            for (Visita v : visitas) {
                Object[] fila = {
                        v.getIdVisita(),
                        v.getNombrePaciente(),
                        v.getNombreMedico(),
                        v.getFechaHora(),
                        v.getMotivo(),
                        v.getEstado()
                };
                modeloTabla.addRow(fila);
            }

            if (visitas.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No se encontraron visitas",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al buscar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filtrarPorEstado() {
        String estadoSeleccionado = cmbFiltroEstado.getSelectedItem().toString();

        modeloTabla.setRowCount(0);

        try {
            List<Visita> visitas;

            if (estadoSeleccionado.equals("Todas")) {
                visitas = dao.obtenerTodas();
            } else {
                visitas = dao.obtenerPorEstado(estadoSeleccionado);
            }

            for (Visita v : visitas) {
                Object[] fila = {
                        v.getIdVisita(),
                        v.getNombrePaciente(),
                        v.getNombreMedico(),
                        v.getFechaHora(),
                        v.getMotivo(),
                        v.getEstado()
                };
                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al filtrar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionarVisita() {
        int filaSeleccionada = tablaVisitas.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int idVisita = Integer.parseInt(tablaVisitas.getValueAt(filaSeleccionada, 0).toString());

            try {
                Visita visita = dao.obtenerPorId(idVisita);

                if (visita != null) {
                    txtId.setText(String.valueOf(visita.getIdVisita()));
                    txtIdPaciente.setText(String.valueOf(visita.getIdPaciente()));
                    txtNombrePaciente.setText(visita.getNombrePaciente());
                    txtIdMedico.setText(String.valueOf(visita.getIdMedico()));
                    txtNombreMedico.setText(visita.getNombreMedico());

                    String fechaHoraStr = visita.getFechaHora().toString();
                    if (fechaHoraStr.length() > 16) {
                        fechaHoraStr = fechaHoraStr.substring(0, 16);
                    }
                    txtFechaHora.setText(fechaHoraStr);

                    txtMotivo.setText(visita.getMotivo());
                    txtDiagnostico.setText(visita.getDiagnostico());
                    txtTratamiento.setText(visita.getTratamiento());
                    txtNotas.setText(visita.getNotas());
                    cmbEstado.setSelectedItem(visita.getEstado());
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Error al cargar detalles: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarVisitas() {
        modeloTabla.setRowCount(0);

        try {
            List<Visita> visitas = dao.obtenerTodas();

            for (Visita v : visitas) {
                Object[] fila = {
                        v.getIdVisita(),
                        v.getNombrePaciente(),
                        v.getNombreMedico(),
                        v.getFechaHora(),
                        v.getMotivo(),
                        v.getEstado()
                };
                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar visitas: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtIdPaciente.setText("");
        txtNombrePaciente.setText("");
        txtIdMedico.setText("");
        txtNombreMedico.setText("");
        txtFechaHora.setText("");
        txtMotivo.setText("");
        txtDiagnostico.setText("");
        txtTratamiento.setText("");
        txtNotas.setText("");
        cmbEstado.setSelectedIndex(0);
        txtBuscar.setText("");
        cmbFiltroEstado.setSelectedIndex(0);
        tablaVisitas.clearSelection();
    }

    private boolean validarCampos() {
        if (txtIdPaciente.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El ID del paciente es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtIdPaciente.requestFocus();
            return false;
        }

        if (txtIdMedico.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El ID del médico es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtIdMedico.requestFocus();
            return false;
        }

        if (txtFechaHora.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "La fecha y hora son obligatorias",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtFechaHora.requestFocus();
            return false;
        }

        if (txtMotivo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El motivo de la visita es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtMotivo.requestFocus();
            return false;
        }

        // Validar formato de fecha
        try {
            Timestamp.valueOf(txtFechaHora.getText().trim() + ":00");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Formato de fecha inválido. Use: yyyy-MM-dd HH:mm",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtFechaHora.requestFocus();
            return false;
        }

        return true;
    }

    private void seleccionarPaciente() {
        // Aquí puedes implementar un diálogo para seleccionar paciente de la BD
        JOptionPane.showMessageDialog(this,
                "Funcionalidad para seleccionar paciente\n" +
                        "Ingrese el ID del paciente manualmente por ahora",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void seleccionarMedico() {
        // Aquí puedes implementar un diálogo para seleccionar médico de la BD
        JOptionPane.showMessageDialog(this,
                "Funcionalidad para seleccionar médico\n" +
                        "Ingrese el ID del médico manualmente por ahora",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GestionVisitas ventana = new GestionVisitas();
            ventana.setVisible(true);
        });
    }
}