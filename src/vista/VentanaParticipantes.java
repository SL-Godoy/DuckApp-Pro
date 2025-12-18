package vista;

import controlador.ControladorParticipante;
import modelo.Participante;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaParticipantes extends JFrame {
    private JPanel panelPrincipal;
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtDocumento;
    private JTextField txtNumeroPato;
    private JButton btnAgregar;
    private JTable tablaParticipantes;
    private JTextField txtBuscar;
    private JButton btnBuscar;
    private JButton btnEliminar;

    private ControladorParticipante controlador;
    private DefaultTableModel modeloTabla;

    public VentanaParticipantes(ControladorParticipante controlador) {
        this.controlador = controlador;

        setTitle("Menu");
        setContentPane(panelPrincipal);
        setSize(700, 550);
        setLocationRelativeTo(null);
        configurarTabla();
        cargarTabla();
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarParticipante();
            }
        });
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarParticipante();
            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarParticipante();
            }
        });
    }

    private void configurarTabla() {
        String[] columnas = {"Nombre", "Edad", "Documento", "Categoría", "Número Pato", "Podios"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaParticipantes.setModel(modeloTabla);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Participante p : controlador.getParticipantes()) {
            Object[] fila = {
                    p.getNombre(), p.getEdad(), p.getDocumento(), p.getCategoria(), p.getNumeroPato(), p.getPodios()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void agregarParticipante() {
        try {
            String nombre = txtNombre.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            String documento = txtDocumento.getText().trim();
            int numeroPato = Integer.parseInt(txtNumeroPato.getText().trim());

            if (controlador.agregarParticipante(nombre, edad, documento, numeroPato)) {
                JOptionPane.showMessageDialog(this, "Participante agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error: Verifique que los datos sean correctos y unicos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese valores numéricos validos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarParticipante() {
        String busqueda = txtBuscar.getText().trim();
        if (busqueda.isEmpty()) {
            cargarTabla();
            return;
        }

        modeloTabla.setRowCount(0);
        for (Participante p : controlador.getParticipantes()) {
            if (p.getNombre().toLowerCase().contains(busqueda.toLowerCase()) ||
                    p.getDocumento().contains(busqueda)) {
                Object[] fila = {
                        p.getNombre(),
                        p.getEdad(),
                        p.getDocumento(),
                        p.getCategoria(),
                        p.getNumeroPato(),
                        p.getPodios()
                };
                modeloTabla.addRow(fila);
            }
        }
    }

    private void eliminarParticipante() {
        int filaSeleccionada = tablaParticipantes.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un participante para eliminar",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String documento = (String) modeloTabla.getValueAt(filaSeleccionada, 2);
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este participante?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (controlador.eliminarParticipante(documento)) {
                JOptionPane.showMessageDialog(this,
                        "Participante eliminado exitosamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
            }
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtEdad.setText("");
        txtDocumento.setText("");
        txtNumeroPato.setText("");
    }
}