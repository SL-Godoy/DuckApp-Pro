package vista;

import controlador.ControladorCarrera;
import controlador.ControladorEstadisticas;
import controlador.ControladorParticipante;
import util.Persistencia;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MenuPrincipal extends JFrame {
    private JPanel panelPrincipal;
    private JButton btnParticipantes;
    private JButton btnCarreras;
    private JButton btnSimulacion;
    private JButton btnEstadisticas;
    private JButton btnSalir;

    private ControladorParticipante controladorParticipante;
    private ControladorCarrera controladorCarrera;
    private ControladorEstadisticas controladorEstadisticas;

    public MenuPrincipal() {
        controladorParticipante = new ControladorParticipante();
        controladorCarrera = new ControladorCarrera(controladorParticipante);
        controladorEstadisticas = new ControladorEstadisticas(controladorParticipante, controladorCarrera);
        cargarDatos();

        setTitle("Menu");
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);

        // Evento para guardar datos al cerrar
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardarYSalir();
            }
        });

        btnParticipantes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                VentanaParticipantes ventana = new VentanaParticipantes(controladorParticipante);
                ventana.setVisible(true);
            }
        });

        btnCarreras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                VentanaCarreras ventana = new VentanaCarreras(controladorCarrera, controladorParticipante);
                ventana.setVisible(true);
            }
        });

        btnSimulacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controladorCarrera.getCarrerasDisponibles().isEmpty()) {
                    JOptionPane.showMessageDialog(MenuPrincipal.this, "No hay carreras disponibles para simular", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                VentanaSimulacion ventana = new VentanaSimulacion(controladorCarrera);
                ventana.setVisible(true);
            }
        });

        btnEstadisticas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                VentanaEstadisticas ventana = new VentanaEstadisticas(controladorEstadisticas);
                ventana.setVisible(true);
            }
        });

        // Botón Salir
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarYSalir();
            }
        });
    }

    // Cargar datos desde los archivos
    private void cargarDatos() {
        controladorParticipante.setParticipantes(Persistencia.cargarParticipantes());
        controladorCarrera.setCarreras(Persistencia.cargarCarreras());
        controladorCarrera.setResultados(Persistencia.cargarResultados());
    }

    // Guarda datos y sale
    private void guardarYSalir() {
        Persistencia.guardarParticipantes(controladorParticipante.getParticipantes());
        Persistencia.guardarCarreras(controladorCarrera.getCarreras());
        Persistencia.guardarResultados(controladorCarrera.getResultados());
        System.exit(0);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MenuPrincipal menu = new MenuPrincipal();
                menu.setVisible(true);
            }
        });
    }
}