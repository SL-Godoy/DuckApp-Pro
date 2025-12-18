package vista;

import controlador.ControladorEstadisticas;
import modelo.Participante;
import modelo.Resultado;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaEstadisticas extends JFrame {
    private JPanel panelPrincipal;
    private JLabel lblMejorParticipante;
    private JLabel lblPodiosMejor;
    private JLabel lblPatoRapido;
    private JLabel lblTiempoPromedio;
    private JLabel lblTotalCarreras;
    private JLabel lblCarrerasCompletadas;
    private JTable tablaResultados;
    private JButton btnExportar;

    private ControladorEstadisticas controlador;
    private DefaultTableModel modeloTabla;

    public VentanaEstadisticas(ControladorEstadisticas controlador) {
        this.controlador = controlador;

        setTitle("Menu");
        setContentPane(panelPrincipal);
        setSize(650, 550);
        setLocationRelativeTo(null);

        configurarTabla();
        cargarEstadisticas();
        cargarResultados();

        btnExportar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exportarResultados();
            }
        });
    }

    private void configurarTabla() {
        String[] columnas = {"Carrera", "Categoría", "Ganador", "Tiempo (segundos)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaResultados.setModel(modeloTabla);
    }

    private void cargarEstadisticas() {
        // Participante con más podios
        Participante mejorPodios = controlador.getParticipanteConMasPodios();
        if (mejorPodios != null) {
            lblMejorParticipante.setText(mejorPodios.getNombre() + " (Pato #" +
                    mejorPodios.getNumeroPato() + ")");
            lblPodiosMejor.setText(String.valueOf(mejorPodios.getPodios()));
        } else {
            lblMejorParticipante.setText("Sin datos");
            lblPodiosMejor.setText("0");
        }

        // Pato más rápido
        Participante masRapido = controlador.getPatoMasRapido();
        if (masRapido != null) {
            lblPatoRapido.setText(masRapido.getNombre() + " (Pato #" +
                    masRapido.getNumeroPato() + ")");
            lblTiempoPromedio.setText(String.format("%.2f segundos", masRapido.getTiempoPromedio()));
        } else {
            lblPatoRapido.setText("Sin datos");
            lblTiempoPromedio.setText("-");
        }

        // Totales
        lblTotalCarreras.setText(String.valueOf(
                controlador.getControladorCarrera().getCantidadCarreras()));
        lblCarrerasCompletadas.setText(String.valueOf(
                controlador.getControladorCarrera().getCantidadResultados()));
    }

    private void cargarResultados() {
        modeloTabla.setRowCount(0);
        for (Resultado r : controlador.getControladorCarrera().getResultados()) {
            if (r.getGanador() != null) {
                Object[] fila = {
                        r.getCarrera().getNombre(),
                        r.getCarrera().getCategoria(),
                        r.getGanador().getNombre() + " (Pato #" + r.getGanador().getNumeroPato() + ")",
                        String.format("%.2f", r.getTiempoGanador())
                };
                modeloTabla.addRow(fila);
            }
        }
    }

    private void exportarResultados() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new java.io.File("resultados_duckapp.txt"));

        int opcion = fileChooser.showSaveDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            String nombreArchivo = fileChooser.getSelectedFile().getAbsolutePath();

            if (controlador.exportarResultados(nombreArchivo)) {
                JOptionPane.showMessageDialog(this, "Resultados exportados exitosamente en:\n" + nombreArchivo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Error al exportar los resultados", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}