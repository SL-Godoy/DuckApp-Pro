package vista;

import controlador.ControladorCarrera;
import controlador.ControladorParticipante;
import modelo.Carrera;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VentanaCarreras extends JFrame {
    private JPanel panelPrincipal;
    private JTextField txtNombreCarrera;
    private JComboBox<String> cmbCategoria;
    private JLabel lblParticipantesDisponibles;
    private JButton btnCrearCarrera;
    private JTable tablaCarreras;
    private JButton btnActualizar;

    private ControladorCarrera controladorCarrera;
    private ControladorParticipante controladorParticipante;
    private DefaultTableModel modeloTabla;

    public VentanaCarreras(ControladorCarrera controladorCarrera, ControladorParticipante controladorParticipante) {
        this.controladorCarrera = controladorCarrera;
        this.controladorParticipante = controladorParticipante;

        setTitle("Menu");
        setContentPane(panelPrincipal);
        setSize(650, 500);
        setLocationRelativeTo(null);

        configurarTabla();
        cargarTabla();
        actualizarParticipantesDisponibles();

        // Actualiza los participantes disponibles cuando cambias de categoria
        cmbCategoria.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarParticipantesDisponibles();
            }
        });

        btnCrearCarrera.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearCarrera();
            }
        });

        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarTabla();
            }
        });
    }

    private void configurarTabla() {
        String[] columnas = {"Nombre", "Categoría", "Participantes", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCarreras.setModel(modeloTabla);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Carrera c : controladorCarrera.getCarreras()) {
            Object[] fila = {
                    c.getNombre(), c.getCategoria(), c.getParticipantes().size(), c.isCompletada() ? "Completada" : "Pendiente"
            };
            modeloTabla.addRow(fila);
        }
    }

    private void actualizarParticipantesDisponibles() {
        String categoriaSeleccionada = (String) cmbCategoria.getSelectedItem();
        int cantidad = controladorParticipante.obtenerPorCategoria(categoriaSeleccionada).size();
        lblParticipantesDisponibles.setText(String.valueOf(cantidad));
    }

    private void crearCarrera() {
        String nombre = txtNombreCarrera.getText().trim();
        String categoria = (String) cmbCategoria.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese un nombre para la carrera", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int participantesDisponibles = controladorParticipante.obtenerPorCategoria(categoria).size();
        if (participantesDisponibles < 2) {
            JOptionPane.showMessageDialog(this, "Se necesitan al menos 2 participantes en la categoría " + categoria, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Date fecha = new Date();
        if (controladorCarrera.crearCarrera(nombre, categoria, fecha)) {
            JOptionPane.showMessageDialog(this, "Carrera creada exitosamente con " + participantesDisponibles + " participantes", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtNombreCarrera.setText("");
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al crear la carrera", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}