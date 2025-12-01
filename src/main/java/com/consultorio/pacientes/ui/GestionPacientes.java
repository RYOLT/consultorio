package com.consultorio.pacientes.ui;

import com.consultorio.pacientes.Paciente;
import com.consultorio.pacientes.dao.PacienteDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class GestionPacientes extends JFrame {

    // DAO
    private PacienteDAO dao;

    // Componentes del formulario
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtFechaRegistro;
    private JTextField txtBuscar;

    // Botones
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnBuscar;

    // Tabla
    private JTable tablaPacientes;
    private DefaultTableModel modeloTabla;

    public GestionPacientes() {
        dao = new PacienteDAO();
        inicializarComponentes();
        configurarVentana();
        cargarPacientes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.NORTH);

        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);

        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "Datos del Paciente",
                0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)
        ));
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(15);
        txtId.setEnabled(false);
        txtId.setBackground(new Color(240, 240, 240));
        panel.add(txtId, gbc);

        // Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(15);
        panel.add(txtNombre, gbc);

        // Teléfono
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 3;
        txtTelefono = new JTextField(15);
        panel.add(txtTelefono, gbc);

        // Correo
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 3;
        txtCorreo = new JTextField(15);
        panel.add(txtCorreo, gbc);

        // Fecha de Registro
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Fecha Registro:"), gbc);
        gbc.gridx = 1;
        txtFechaRegistro = new JTextField(15);
        txtFechaRegistro.setEnabled(false);
        txtFechaRegistro.setBackground(new Color(240, 240, 240));
        txtFechaRegistro.setText(LocalDate.now().toString());
        panel.add(txtFechaRegistro, gbc);

        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.WHITE);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(25);
        panelBusqueda.add(txtBuscar);
        btnBuscar = crearBoton("Buscar", new Color(100, 149, 237));
        panelBusqueda.add(btnBuscar);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        // Configurar tabla
        String[] columnas = {"ID", "Nombre", "Teléfono", "Correo", "Fecha Registro"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaPacientes = new JTable(modeloTabla);
        tablaPacientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaPacientes.setRowHeight(25);
        tablaPacientes.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaPacientes.getTableHeader().setBackground(new Color(70, 130, 180));
        tablaPacientes.getTableHeader().setForeground(Color.WHITE);

        // Ajustar ancho de columnas
        tablaPacientes.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaPacientes.getColumnModel().getColumn(1).setPreferredWidth(200);
        tablaPacientes.getColumnModel().getColumn(2).setPreferredWidth(120);
        tablaPacientes.getColumnModel().getColumn(3).setPreferredWidth(200);
        tablaPacientes.getColumnModel().getColumn(4).setPreferredWidth(120);

        tablaPacientes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarPaciente();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaPacientes);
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

        btnNuevo.addActionListener(e -> nuevoPaciente());
        btnGuardar.addActionListener(e -> guardarPaciente());
        btnActualizar.addActionListener(e -> actualizarPaciente());
        btnEliminar.addActionListener(e -> eliminarPaciente());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarPaciente());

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
        setTitle("Gestión de Pacientes - Sistema Consultorio");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
    }

    // ============ MÉTODOS DE ACCIÓN ============

    private void nuevoPaciente() {
        limpiarCampos();
        txtFechaRegistro.setText(LocalDate.now().toString());
        txtNombre.requestFocus();
    }

    private void guardarPaciente() {
        if (validarCampos()) {
            try {
                Paciente paciente = new Paciente(
                        txtNombre.getText().trim(),
                        txtTelefono.getText().trim(),
                        txtCorreo.getText().trim(),
                        Date.valueOf(LocalDate.now())
                );

                if (dao.agregarPaciente(paciente)) {
                    JOptionPane.showMessageDialog(this,
                            "Paciente guardado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarPacientes();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al guardar el paciente",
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

    private void actualizarPaciente() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un paciente de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                Paciente paciente = new Paciente(
                        Integer.parseInt(txtId.getText()),
                        txtNombre.getText().trim(),
                        txtTelefono.getText().trim(),
                        txtCorreo.getText().trim(),
                        Date.valueOf(txtFechaRegistro.getText())
                );

                if (dao.actualizarPaciente(paciente)) {
                    JOptionPane.showMessageDialog(this,
                            "Paciente actualizado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarPacientes();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al actualizar el paciente",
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

    private void eliminarPaciente() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un paciente de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar a " + txtNombre.getText() + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(txtId.getText());

                if (dao.eliminarPaciente(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Paciente eliminado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarPacientes();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al eliminar el paciente",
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

    private void buscarPaciente() {
        String textoBusqueda = txtBuscar.getText().trim();

        modeloTabla.setRowCount(0);

        try {
            List<Paciente> pacientes;

            if (textoBusqueda.isEmpty()) {
                pacientes = dao.obtenerTodos();
            } else {
                pacientes = dao.buscar(textoBusqueda);
            }

            for (Paciente p : pacientes) {
                Object[] fila = {
                        p.getIdPaciente(),
                        p.getNombre(),
                        p.getTelefono(),
                        p.getCorreo(),
                        p.getFechaRegistro()
                };
                modeloTabla.addRow(fila);
            }

            if (pacientes.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No se encontraron pacientes",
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

    private void seleccionarPaciente() {
        int filaSeleccionada = tablaPacientes.getSelectedRow();
        if (filaSeleccionada >= 0) {
            txtId.setText(tablaPacientes.getValueAt(filaSeleccionada, 0).toString());
            txtNombre.setText(tablaPacientes.getValueAt(filaSeleccionada, 1).toString());
            txtTelefono.setText(tablaPacientes.getValueAt(filaSeleccionada, 2).toString());
            txtCorreo.setText(tablaPacientes.getValueAt(filaSeleccionada, 3).toString());
            txtFechaRegistro.setText(tablaPacientes.getValueAt(filaSeleccionada, 4).toString());
        }
    }

    private void cargarPacientes() {
        modeloTabla.setRowCount(0);

        try {
            List<Paciente> pacientes = dao.obtenerTodos();

            for (Paciente p : pacientes) {
                Object[] fila = {
                        p.getIdPaciente(),
                        p.getNombre(),
                        p.getTelefono(),
                        p.getCorreo(),
                        p.getFechaRegistro()
                };
                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar pacientes: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtFechaRegistro.setText(LocalDate.now().toString());
        txtBuscar.setText("");
        tablaPacientes.clearSelection();
    }

    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El nombre es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return false;
        }

        if (txtTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El teléfono es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return false;
        }

        if (txtCorreo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "El correo es obligatorio",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtCorreo.requestFocus();
            return false;
        }

        // Validación básica de correo
        String correo = txtCorreo.getText().trim();
        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(this,
                    "El correo electrónico no es válido",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtCorreo.requestFocus();
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GestionPacientes ventana = new GestionPacientes();
            ventana.setVisible(true);
        });
    }
}