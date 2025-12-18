package controlador;

import modelo.Participante;
import modelo.Resultado;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class ControladorEstadisticas {
    private ControladorParticipante controladorParticipante;
    private ControladorCarrera controladorCarrera;

    public ControladorEstadisticas(ControladorParticipante cp, ControladorCarrera cc) {
        this.controladorParticipante = cp;
        this.controladorCarrera = cc;
    }

    // participante con más podios
    public Participante getParticipanteConMasPodios() {
        Participante mejor = null;
        int maxPodios = 0;

        for (Participante p : controladorParticipante.getParticipantes()) {
            if (p.getPodios() > maxPodios) {
                maxPodios = p.getPodios();
                mejor = p;
            }
        }

        return mejor;
    }

    // pato mas rapido (menor tiempo promedio)
    public Participante getPatoMasRapido() {
        Participante masRapido = null;
        double menorTiempo = Double.MAX_VALUE;

        for (Participante p : controladorParticipante.getParticipantes()) {
            if (p.getCarrerasCompletadas() > 0 && p.getTiempoPromedio() < menorTiempo) {
                menorTiempo = p.getTiempoPromedio();
                masRapido = p;
            }
        }

        return masRapido;
    }

    public ControladorCarrera getControladorCarrera() {
        return controladorCarrera;
    }

    // Exportar resultados a archivo TXT
    public boolean exportarResultados(String nombreArchivo) {
        try {
            FileWriter writer = new FileWriter(nombreArchivo);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

            writer.write("\n");
            writer.write("     DUCK APP PRO - RESULTADOS\n");
            writer.write("\n\n");

            // Estadísticas generales
            writer.write("ESTADÍSTICAS GENERALES:\n");
            writer.write("Total de participantes: " +
                    controladorParticipante.getCantidadParticipantes() + "\n");
            writer.write("Total de carreras: " +
                    controladorCarrera.getCantidadCarreras() + "\n");
            writer.write("Carreras completadas: " +
                    controladorCarrera.getCantidadResultados() + "\n\n");

            // Participante con más podios
            Participante mejorPodios = getParticipanteConMasPodios();
            if (mejorPodios != null) {
                writer.write("PARTICIPANTE CON MÁS PODIOS:\n");
                writer.write("Nombre: " + mejorPodios.getNombre() + "\n");
                writer.write("Pato #" + mejorPodios.getNumeroPato() + "\n");
                writer.write("Podios: " + mejorPodios.getPodios() + "\n\n");
            }

            // Pato mas rápido
            Participante masRapido = getPatoMasRapido();
            if (masRapido != null) {
                writer.write("PATO MÁS RÁPIDO:\n");
                writer.write("Nombre: " + masRapido.getNombre() + "\n");
                writer.write("Pato #" + masRapido.getNumeroPato() + "\n");
                writer.write("Tiempo promedio: " +
                        String.format("%.2f", masRapido.getTiempoPromedio()) + " seg\n\n");
            }

            // Resultados de carreras
            writer.write("========================================\n");
            writer.write("RESULTADOS DE CARRERAS:\n");
            writer.write("========================================\n\n");

            ArrayList<Resultado> resultados = controladorCarrera.getResultados();
            for (int i = 0; i < resultados.size(); i++) {
                Resultado r = resultados.get(i);
                writer.write("Carrera #" + (i + 1) + ": " + r.getCarrera().getNombre() + "\n");
                writer.write("Categoría: " + r.getCarrera().getCategoria() + "\n");
                writer.write("Fecha: " + sdf.format(r.getFechaCarrera()) + "\n");
                writer.write("Podio:\n");

                ArrayList<Participante> podio = r.getPodio();
                ArrayList<Double> tiempos = r.getTiempos();

                for (int j = 0; j < podio.size(); j++) {
                    writer.write("  " + (j + 1) + ". " +
                            podio.get(j).getNombre() + " (Pato #" +
                            podio.get(j).getNumeroPato() + ")");
                    if (j < tiempos.size()) {
                        writer.write(" - Tiempo: " +
                                String.format("%.2f", tiempos.get(j)) + " seg");
                    }
                    writer.write("\n");
                }
                writer.write("\n");
            }

            writer.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}