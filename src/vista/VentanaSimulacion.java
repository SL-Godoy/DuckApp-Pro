package vista;

import controlador.ControladorCarrera;
import modelo.Carrera;
import modelo.Participante;
import modelo.Resultado;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

public class VentanaSimulacion extends JFrame {
    private JPanel panelPrincipal;
    private JComboBox<Carrera> cmbCarreras;
    private JButton btnIniciar;
    private JPanel panelCarrera;
    private JTextArea txtPodio;

    private ControladorCarrera controlador;
    private Timer timer;
    private ArrayList<Integer> posiciones;
    private ArrayList<Participante> participantes;
    private ArrayList<Double> tiempos;
    private Random random;
    private int metaX = 650;
    private boolean carreraEnCurso = false;
    private long tiempoInicio;

    public VentanaSimulacion(ControladorCarrera controlador) {
        this.controlador = controlador;
        this.random = new Random();

        setTitle("Menu");
        setContentPane(panelPrincipal);
        setSize(850, 650);
        setLocationRelativeTo(null);

        // Configurar el panel de carrera para dibujar
        panelCarrera.setPreferredSize(new Dimension(750, 300));

        cargarCarreras();

        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarCarrera();
            }
        });
    }

    private void cargarCarreras() {
        cmbCarreras.removeAllItems();
        for (Carrera c : controlador.getCarrerasDisponibles()) {
            cmbCarreras.addItem(c);
        }
    }

    private void iniciarCarrera() {
        if (carreraEnCurso) {
            return;
        }

        Carrera carreraSeleccionada = (Carrera) cmbCarreras.getSelectedItem();
        if (carreraSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una carrera", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        participantes = carreraSeleccionada.getParticipantes();
        if (participantes.size() < 2) {
            JOptionPane.showMessageDialog(this, "La carrera debe tener al menos 2 participantes", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Inicializar posiciones
        posiciones = new ArrayList<>();
        tiempos = new ArrayList<>();
        for (int i = 0; i < participantes.size(); i++) {
            posiciones.add(30);
            tiempos.add(0.0);
        }

        txtPodio.setText("La carrera está en curso...\n\nAnima a tu pato favorito!");
        carreraEnCurso = true;
        btnIniciar.setEnabled(false);
        tiempoInicio = System.currentTimeMillis();

        // Crear un JPanel personalizado para dibujar
        final JPanel panelDibujo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarCarrera(g);
            }
        };
        panelDibujo.setBackground(Color.WHITE);
        panelDibujo.setPreferredSize(new Dimension(750, 300));

        // Reemplazar el panel de carrera
        panelCarrera.removeAll();
        panelCarrera.setLayout(new BorderLayout());
        panelCarrera.add(panelDibujo, BorderLayout.CENTER);
        panelCarrera.revalidate();

        // Timer para animar la carrera
        timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarCarrera();
                panelDibujo.repaint();
            }
        });
        timer.start();
    }

    private void actualizarCarrera() {
        boolean hayGanador = false;

        // Mover cada pato aleatoriamente
        for (int i = 0; i < posiciones.size(); i++) {
            int avance = random.nextInt(8) + 3; // Avance entre 3 y 10 píxeles
            posiciones.set(i, posiciones.get(i) + avance);

            // Verificar si llegó a la meta
            if (posiciones.get(i) >= metaX && tiempos.get(i) == 0.0) {
                double tiempo = (System.currentTimeMillis() - tiempoInicio) / 1000.0;
                tiempos.set(i, tiempo);
                hayGanador = true;
            }
        }

        // Verificar si todos terminaron
        boolean todosTerminaron = true;
        for (Double t : tiempos) {
            if (t == 0.0) {
                todosTerminaron = false;
                break;
            }
        }

        if (todosTerminaron) {
            timer.stop();
            finalizarCarrera();
        }
    }

    private void dibujarCarrera(Graphics g) {
        if (!carreraEnCurso || participantes == null) {
            return;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int altura = panelCarrera.getHeight();
        int ancho = panelCarrera.getWidth();

        // Dibujar línea de meta
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(metaX, 0, metaX, altura);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("META", metaX - 25, 20);

        // Dibujar carriles y patos
        int alturaPorCarril = altura / Math.max(participantes.size(), 1);
        for (int i = 0; i < participantes.size(); i++) {
            int y = alturaPorCarril * i + alturaPorCarril / 2;
            int x = posiciones.get(i);

            // Dibujar línea de carril
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.setStroke(new BasicStroke(1));
            if (i > 0) {
                g2d.drawLine(0, alturaPorCarril * i, ancho, alturaPorCarril * i);
            }

            // Dibujar pato (círculo amarillo)
            g2d.setColor(Color.YELLOW);
            g2d.fillOval(x, y - 15, 30, 30);
            g2d.setColor(Color.ORANGE);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawOval(x, y - 15, 30, 30);

            // Dibujar ojos del pato
            g2d.setColor(Color.BLACK);
            g2d.fillOval(x + 18, y - 8, 4, 4);

            // Número de pato
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            String numero = "#" + participantes.get(i).getNumeroPato();
            g2d.drawString(numero, x + 5, y + 5);

            // Nombre del participante al inicio del carril
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            g2d.drawString(participantes.get(i).getNombre(), 5, y + 5);

            // Mostrar tiempo si ya terminó
            if (tiempos.get(i) > 0.0) {
                g2d.setColor(Color.RED);
                g2d.setFont(new Font("Arial", Font.BOLD, 12));
                g2d.drawString(String.format("%.2fs", tiempos.get(i)), x + 35, y + 5);
            }
        }

        // Dibujar línea de salida
        g2d.setColor(Color.GREEN);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(20, 0, 20, altura);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("SALIDA", 10, altura - 10);
    }

    private void finalizarCarrera() {
        // Crear resultado y ordenar por tiempo
        Carrera carrera = (Carrera) cmbCarreras.getSelectedItem();
        Resultado resultado = new Resultado(carrera);

        // Encontrar top 3
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < participantes.size(); i++) {
            indices.add(i);
        }

        // Ordenar por tiempo
        indices.sort((a, b) -> Double.compare(tiempos.get(a), tiempos.get(b)));

        // Agregar al podio
        for (int i = 0; i < Math.min(3, indices.size()); i++) {
            int idx = indices.get(i);
            resultado.agregarAlPodio(participantes.get(idx), tiempos.get(idx));
        }

        // Registrar resultado
        controlador.registrarResultado(resultado);

        // Mostrar podio
        mostrarPodio(resultado);

        carreraEnCurso = false;
        btnIniciar.setEnabled(true);
        cargarCarreras(); // Actualizar lista de carreras disponibles
    }

    private void mostrarPodio(Resultado resultado) {
        StringBuilder sb = new StringBuilder();
        sb.append(" ¡CARRERA FINALIZADA! \n\n");
        sb.append("          PODIO\n");

        ArrayList<Participante> podio = resultado.getPodio();
        ArrayList<Double> tiemposPodio = resultado.getTiempos();

        String[] medallas = {"🥇", "🥈", "🥉"};
        String[] lugares = {"PRIMER", "SEGUNDO", "TERCER"};

        for (int i = 0; i < podio.size(); i++) {
            sb.append(medallas[i]).append(" ").append(lugares[i]).append(" LUGAR:\n");
            sb.append("   Participante: ").append(podio.get(i).getNombre()).append("\n");
            sb.append("   Pato #").append(podio.get(i).getNumeroPato()).append("\n");
            sb.append("   Tiempo: ").append(String.format("%.2f", tiemposPodio.get(i))).append(" segundos\n\n");
        }

        txtPodio.setText(sb.toString());

        JOptionPane.showMessageDialog(this,
                "Carrera finalizada!\n\n" + "🥇 Ganador: " + podio.get(0).getNombre() + "\nTiempo: " + String.format("%.2f", tiemposPodio.get(0)) + " segundos", "Tenemos un ganador!", JOptionPane.INFORMATION_MESSAGE);
    }
}