package com.consultorio.medicos.ui;

import com.consultorio.medicos.Medicos;
import com.consultorio.medicos.dao.MedicosDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class GestionMedicos extends JFrame {

    // DAO
    private MedicosDAO dao;

    // Componentes del formulario
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtEspecialidad;
    private JTextField txtTelefono;
    private JTextField txtBuscar;

    // Botones
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnBuscar;

    // Tabla
    private JTable tablaMedicos;
    private DefaultTableModel modeloTabla;

    public GestionMedicos() {
        dao = new MedicosDAO();
        inicializarComponentes();
        configurarVentana();
        cargarMedicos();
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
                "Datos del Médico",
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

        // Especialidad
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Especialidad:"), gbc);
        gbc.gridx = 3;
        txtEspecialidad = new JTextField(15);
        panel.add(txtEspecialidad, gbc);

        // Teléfono
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 3;
        txtTelefono = new JTextField(15);
        panel.add(txtTelefono, gbc);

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
        txtBuscar = new JTextField(20);
        panelBusqueda.add(txtBuscar);
        btnBuscar = crearBoton("Buscar", new Color(100, 149, 237));
        panelBusqueda.add(btnBuscar);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        // Configurar tabla
        String[] columnas = {"ID", "Nombre", "Especialidad", "Teléfono"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaMedicos = new JTable(modeloTabla);
        tablaMedicos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaMedicos.setRowHeight(25);
        tablaMedicos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaMedicos.getTableHeader().setBackground(new Color(70, 130, 180));
        tablaMedicos.getTableHeader().setForeground(Color.WHITE);

        tablaMedicos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarMedico();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaMedicos);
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

        btnNuevo.addActionListener(e -> nuevoMedico());
        btnGuardar.addActionListener(e -> guardarMedico());
        btnActualizar.addActionListener(e -> actualizarMedico());
        btnEliminar.addActionListener(e -> eliminarMedico());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarMedico());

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
        setTitle("Gestión de Médicos - Sistema Consultorio");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
    }

    // ============ MÉTODOS DE ACCIÓN CON BASE DE DATOS ============

    private void nuevoMedico() {
        limpiarCampos();
        txtNombre.requestFocus();
    }

    private void guardarMedico() {
        if (validarCampos()) {
            try {
                Medicos medico = new Medicos(
                        txtNombre.getText().trim(),
                        txtEspecialidad.getText().trim(),
                        txtTelefono.getText().trim()
                );

                if (dao.agregarMedico(medico)) {
                    JOptionPane.showMessageDialog(this,
                            "Médico guardado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarMedicos();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al guardar el médico",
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

    private void actualizarMedico() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un médico de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                Medicos medico = new Medicos(
                        Integer.parseInt(txtId.getText()),
                        txtNombre.getText().trim(),
                        txtEspecialidad.getText().trim(),
                        txtTelefono.getText().trim()
                );

                if (dao.actualizarMedico(medico)) {
                    JOptionPane.showMessageDialog(this,
                            "Médico actualizado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarMedicos();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al actualizar el médico",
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

    private void eliminarMedico() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un médico de la tabla",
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

                if (dao.eliminarMedico(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Médico eliminado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarMedicos();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al eliminar el médico",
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

    private void buscarMedico() {
        String textoBusqueda = txtBuscar.getText().trim();

        modeloTabla.setRowCount(0);

        try {
            List<Medicos> medicos;

            if (textoBusqueda.isEmpty()) {
                medicos = dao.obtenerTodos();
            } else {
                medicos = dao.buscar(textoBusqueda);
            }

            for (Medicos m : medicos) {
                Object[] fila = {
                        m.getIdMedico(),
                        m.getNombre(),
                        m.getEspecialidad(),
                        m.getTelefono()
                };
                modeloTabla.addRow(fila);
            }

            if (medicos.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No se encontraron médicos",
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

    private void seleccionarMedico() {
        int filaSeleccionada = tablaMedicos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            txtId.setText(tablaMedicos.getValueAt(filaSeleccionada, 0).toString());
            txtNombre.setText(tablaMedicos.getValueAt(filaSeleccionada, 1).toString());
            txtEspecialidad.setText(tablaMedicos.getValueAt(filaSeleccionada, 2).toString());
            txtTelefono.setText(tablaMedicos.getValueAt(filaSeleccionada, 3).toString());
        }
    }

    private void cargarMedicos() {
        modeloTabla.setRowCount(0);

        try {
            List<Medicos> medicos = dao.obtenerTodos();

            for (Medicos m : medicos) {
                Object[] fila = {
                        m.getIdMedico(),
                        m.getNombre(),
                        m.getEspecialidad(),
                        m.getTelefono()
                };
                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar médicos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtEspecialidad.setText("");
        txtTelefono.setText("");
        txtBuscar.setText("");
        tablaMedicos.clearSelection();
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

        if (txtEspecialidad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "La especialidad es obligatoria",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            txtEspecialidad.requestFocus();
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

        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GestionMedicos ventana = new GestionMedicos();
            ventana.setVisible(true);
        });
    }
}