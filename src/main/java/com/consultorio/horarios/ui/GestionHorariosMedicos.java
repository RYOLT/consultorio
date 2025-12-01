package com.consultorio.horarios.ui;

import com.consultorio.horarios.HorarioMedico;
import com.consultorio.horarios.dao.HorariosMedicosDAO;
import com.consultorio.medicos.Medicos;
import com.consultorio.medicos.dao.MedicosDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class GestionHorariosMedicos extends JFrame {

    // DAOs
    private HorariosMedicosDAO horarioDAO;
    private MedicosDAO medicoDAO;

    // Componentes del formulario
    private JTextField txtId;
    private JComboBox<String> cmbMedico;
    private JComboBox<String> cmbDiaSemana;
    private JSpinner spnHoraInicio;
    private JSpinner spnHoraFin;
    private JTextField txtBuscar;
    private JComboBox<String> cmbFiltroDia;

    // Mapeo de médicos
    private java.util.Map<String, Integer> mapaIdMedicos;

    // Botones
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnBuscar;
    private JButton btnFiltrarDia;

    // Tabla
    private JTable tablaHorarios;
    private DefaultTableModel modeloTabla;

    // Días de la semana
    private final String[] DIAS_SEMANA = {
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    public GestionHorariosMedicos() {
        horarioDAO = new HorariosMedicosDAO();
        medicoDAO = new MedicosDAO();
        mapaIdMedicos = new java.util.HashMap<>();

        inicializarComponentes();
        configurarVentana();
        cargarMedicos();
        cargarHorarios();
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
                "Datos del Horario",
                0, 0, new Font("Arial", Font.BOLD, 14), new Color(70, 130, 180)
        ));
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(10);
        txtId.setEnabled(false);
        txtId.setBackground(new Color(240, 240, 240));
        panel.add(txtId, gbc);

        // Médico
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Médico:"), gbc);
        gbc.gridx = 3;
        cmbMedico = new JComboBox<>();
        cmbMedico.setPreferredSize(new Dimension(200, 25));
        panel.add(cmbMedico, gbc);

        // Día de la semana
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Día de la semana:"), gbc);
        gbc.gridx = 1;
        cmbDiaSemana = new JComboBox<>(DIAS_SEMANA);
        panel.add(cmbDiaSemana, gbc);

        // Hora inicio
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Hora inicio:"), gbc);
        gbc.gridx = 3;
        spnHoraInicio = crearSpinnerHora();
        panel.add(spnHoraInicio, gbc);

        // Hora fin
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Hora fin:"), gbc);
        gbc.gridx = 1;
        spnHoraFin = crearSpinnerHora();
        panel.add(spnHoraFin, gbc);

        return panel;
    }

    private JSpinner crearSpinnerHora() {
        SpinnerDateModel model = new SpinnerDateModel();
        JSpinner spinner = new JSpinner(model);

        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, "HH:mm");
        spinner.setEditor(editor);
        spinner.setValue(new java.util.Date());

        return spinner;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.WHITE);

        // Panel de búsqueda y filtros
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(Color.WHITE);

        panelBusqueda.add(new JLabel("Buscar médico:"));
        txtBuscar = new JTextField(15);
        panelBusqueda.add(txtBuscar);
        btnBuscar = crearBoton("Buscar", new Color(100, 149, 237), 90);
        panelBusqueda.add(btnBuscar);

        panelBusqueda.add(Box.createHorizontalStrut(20));

        panelBusqueda.add(new JLabel("Filtrar por día:"));
        String[] diasFiltro = new String[DIAS_SEMANA.length + 1];
        diasFiltro[0] = "Todos";
        System.arraycopy(DIAS_SEMANA, 0, diasFiltro, 1, DIAS_SEMANA.length);
        cmbFiltroDia = new JComboBox<>(diasFiltro);
        panelBusqueda.add(cmbFiltroDia);
        btnFiltrarDia = crearBoton("Filtrar", new Color(60, 179, 113), 90);
        panelBusqueda.add(btnFiltrarDia);

        panel.add(panelBusqueda, BorderLayout.NORTH);

        // Configurar tabla
        String[] columnas = {"ID", "Médico", "Día", "Hora Inicio", "Hora Fin"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaHorarios = new JTable(modeloTabla);
        tablaHorarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaHorarios.setRowHeight(25);
        tablaHorarios.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaHorarios.getTableHeader().setBackground(new Color(70, 130, 180));
        tablaHorarios.getTableHeader().setForeground(Color.WHITE);

        // Ajustar ancho de columnas
        tablaHorarios.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaHorarios.getColumnModel().getColumn(1).setPreferredWidth(200);
        tablaHorarios.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaHorarios.getColumnModel().getColumn(3).setPreferredWidth(100);
        tablaHorarios.getColumnModel().getColumn(4).setPreferredWidth(100);

        tablaHorarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarHorario();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaHorarios);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(new Color(245, 245, 245));

        btnNuevo = crearBoton("Nuevo", new Color(34, 139, 34), 110);
        btnGuardar = crearBoton("Guardar", new Color(70, 130, 180), 110);
        btnActualizar = crearBoton("Actualizar", new Color(255, 165, 0), 110);
        btnEliminar = crearBoton("Eliminar", new Color(220, 20, 60), 110);
        btnLimpiar = crearBoton("Limpiar", new Color(128, 128, 128), 110);

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        btnNuevo.addActionListener(e -> nuevoHorario());
        btnGuardar.addActionListener(e -> guardarHorario());
        btnActualizar.addActionListener(e -> actualizarHorario());
        btnEliminar.addActionListener(e -> eliminarHorario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarHorarios());
        btnFiltrarDia.addActionListener(e -> filtrarPorDia());

        return panel;
    }

    private JButton crearBoton(String texto, Color color, int ancho) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(ancho, 35));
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
        setTitle("Gestión de Horarios Médicos - Sistema Consultorio");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
    }

    // ============ MÉTODOS DE ACCIÓN ============

    private void cargarMedicos() {
        cmbMedico.removeAllItems();
        mapaIdMedicos.clear();

        try {
            List<Medicos> medicos = medicoDAO.obtenerTodos();

            for (Medicos m : medicos) {
                String item = m.getNombre() + " - " + m.getEspecialidad();
                cmbMedico.addItem(item);
                mapaIdMedicos.put(item, m.getIdMedico());
            }

            if (cmbMedico.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "No hay médicos registrados. Por favor, registre médicos primero.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar médicos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void nuevoHorario() {
        limpiarCampos();
        if (cmbMedico.getItemCount() > 0) {
            cmbMedico.setSelectedIndex(0);
        }
    }

    private void guardarHorario() {
        if (validarCampos()) {
            try {
                String medicoSeleccionado = (String) cmbMedico.getSelectedItem();
                int idMedico = mapaIdMedicos.get(medicoSeleccionado);
                String diaSemana = ((String) cmbDiaSemana.getSelectedItem()).toLowerCase();
                LocalTime horaInicio = obtenerHoraDeSpinner(spnHoraInicio);
                LocalTime horaFin = obtenerHoraDeSpinner(spnHoraFin);

                // Validar que hora fin sea mayor que hora inicio
                if (!horaFin.isAfter(horaInicio)) {
                    JOptionPane.showMessageDialog(this,
                            "La hora de fin debe ser posterior a la hora de inicio",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Verificar conflictos
                if (horarioDAO.existeConflicto(idMedico, diaSemana, horaInicio, horaFin, 0)) {
                    JOptionPane.showMessageDialog(this,
                            "Ya existe un horario que se solapa con el ingresado",
                            "Conflicto de horarios",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                HorarioMedico horario = new HorarioMedico(idMedico, diaSemana, horaInicio, horaFin);

                if (horarioDAO.agregarHorario(horario)) {
                    JOptionPane.showMessageDialog(this,
                            "Horario guardado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarHorarios();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al guardar el horario",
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

    private void actualizarHorario() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un horario de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (validarCampos()) {
            try {
                int idHorario = Integer.parseInt(txtId.getText());
                String medicoSeleccionado = (String) cmbMedico.getSelectedItem();
                int idMedico = mapaIdMedicos.get(medicoSeleccionado);
                String diaSemana = ((String) cmbDiaSemana.getSelectedItem()).toLowerCase();
                LocalTime horaInicio = obtenerHoraDeSpinner(spnHoraInicio);
                LocalTime horaFin = obtenerHoraDeSpinner(spnHoraFin);

                if (!horaFin.isAfter(horaInicio)) {
                    JOptionPane.showMessageDialog(this,
                            "La hora de fin debe ser posterior a la hora de inicio",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (horarioDAO.existeConflicto(idMedico, diaSemana, horaInicio, horaFin, idHorario)) {
                    JOptionPane.showMessageDialog(this,
                            "Ya existe un horario que se solapa con el ingresado",
                            "Conflicto de horarios",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                HorarioMedico horario = new HorarioMedico(idHorario, idMedico, diaSemana, horaInicio, horaFin);

                if (horarioDAO.actualizarHorario(horario)) {
                    JOptionPane.showMessageDialog(this,
                            "Horario actualizado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarHorarios();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al actualizar el horario",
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

    private void eliminarHorario() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un horario de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este horario?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(txtId.getText());

                if (horarioDAO.eliminarHorario(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Horario eliminado exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarHorarios();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Error al eliminar el horario",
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

    private void buscarHorarios() {
        String textoBusqueda = txtBuscar.getText().trim();
        modeloTabla.setRowCount(0);

        try {
            List<HorarioMedico> horarios;

            if (textoBusqueda.isEmpty()) {
                horarios = horarioDAO.obtenerTodos();
            } else {
                horarios = horarioDAO.buscarPorMedico(textoBusqueda);
            }

            cargarDatosEnTabla(horarios);

            if (horarios.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No se encontraron horarios",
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

    private void filtrarPorDia() {
        String diaSeleccionado = (String) cmbFiltroDia.getSelectedItem();
        modeloTabla.setRowCount(0);

        try {
            List<HorarioMedico> horarios;

            if (diaSeleccionado.equals("Todos")) {
                horarios = horarioDAO.obtenerTodos();
            } else {
                horarios = horarioDAO.obtenerPorDia(diaSeleccionado.toLowerCase());
            }

            cargarDatosEnTabla(horarios);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al filtrar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionarHorario() {
        int filaSeleccionada = tablaHorarios.getSelectedRow();
        if (filaSeleccionada >= 0) {
            try {
                txtId.setText(tablaHorarios.getValueAt(filaSeleccionada, 0).toString());
                String nombreMedico = tablaHorarios.getValueAt(filaSeleccionada, 1).toString();

                // Buscar el médico en el combo
                for (int i = 0; i < cmbMedico.getItemCount(); i++) {
                    String item = cmbMedico.getItemAt(i);
                    if (item.startsWith(nombreMedico)) {
                        cmbMedico.setSelectedIndex(i);
                        break;
                    }
                }

                String dia = tablaHorarios.getValueAt(filaSeleccionada, 2).toString();
                cmbDiaSemana.setSelectedItem(dia.substring(0, 1).toUpperCase() + dia.substring(1));

                String horaInicioStr = tablaHorarios.getValueAt(filaSeleccionada, 3).toString();
                String horaFinStr = tablaHorarios.getValueAt(filaSeleccionada, 4).toString();

                establecerHoraEnSpinner(spnHoraInicio, horaInicioStr);
                establecerHoraEnSpinner(spnHoraFin, horaFinStr);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void cargarHorarios() {
        modeloTabla.setRowCount(0);

        try {
            List<HorarioMedico> horarios = horarioDAO.obtenerTodos();
            cargarDatosEnTabla(horarios);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar horarios: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatosEnTabla(List<HorarioMedico> horarios) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        for (HorarioMedico h : horarios) {
            Object[] fila = {
                    h.getIdHorario(),
                    h.getNombreMedico(),
                    h.getDiaFormateado(),
                    h.getHoraInicio().format(formatter),
                    h.getHoraFin().format(formatter)
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        if (cmbMedico.getItemCount() > 0) {
            cmbMedico.setSelectedIndex(0);
        }
        cmbDiaSemana.setSelectedIndex(0);
        cmbFiltroDia.setSelectedIndex(0);
        txtBuscar.setText("");

        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.set(java.util.Calendar.HOUR_OF_DAY, 8);
        cal.set(java.util.Calendar.MINUTE, 0);
        spnHoraInicio.setValue(cal.getTime());

        cal.set(java.util.Calendar.HOUR_OF_DAY, 17);
        spnHoraFin.setValue(cal.getTime());

        tablaHorarios.clearSelection();
    }

    private boolean validarCampos() {
        if (cmbMedico.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un médico",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (cmbDiaSemana.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un día de la semana",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private LocalTime obtenerHoraDeSpinner(JSpinner spinner) {
        java.util.Date date = (java.util.Date) spinner.getValue();
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.setTime(date);
        return LocalTime.of(cal.get(java.util.Calendar.HOUR_OF_DAY), cal.get(java.util.Calendar.MINUTE));
    }

    private void establecerHoraEnSpinner(JSpinner spinner, String horaStr) {
        try {
            String[] partes = horaStr.split(":");
            int hora = Integer.parseInt(partes[0]);
            int minuto = Integer.parseInt(partes[1]);

            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.set(java.util.Calendar.HOUR_OF_DAY, hora);
            cal.set(java.util.Calendar.MINUTE, minuto);
            spinner.setValue(cal.getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            GestionHorariosMedicos ventana = new GestionHorariosMedicos();
            ventana.setVisible(true);
        });
    }
}