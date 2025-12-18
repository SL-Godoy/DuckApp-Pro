package controlador;

import modelo.Carrera;
import modelo.Participante;
import modelo.Resultado;
import java.util.ArrayList;
import java.util.Date;

public class ControladorCarrera {
    private ArrayList<Carrera> carreras;
    private ArrayList<Resultado> resultados;
    private ControladorParticipante controladorParticipante;

    public ControladorCarrera(ControladorParticipante controladorParticipante) {
        this.carreras = new ArrayList<>();
        this.resultados = new ArrayList<>();
        this.controladorParticipante = controladorParticipante;
    }

    // Crea nueva carrera
    public boolean crearCarrera(String nombre, String categoria, Date fecha) {
        if (nombre.trim().isEmpty()) {
            return false;
        }

        Carrera nueva = new Carrera(nombre, categoria, fecha);

        // Asignar automaticamente participantes de la categoría
        ArrayList<Participante> participantesCategoria =
                controladorParticipante.obtenerPorCategoria(categoria);

        for (Participante p : participantesCategoria) {
            nueva.agregarParticipante(p);
        }

        carreras.add(nueva);
        return true;
    }

    // carreras no completadas
    public ArrayList<Carrera> getCarrerasDisponibles() {
        ArrayList<Carrera> disponibles = new ArrayList<>();
        for (Carrera c : carreras) {
            if (!c.isCompletada()) {
                disponibles.add(c);
            }
        }
        return disponibles;
    }

    // Registra resultado de carrera
    public void registrarResultado(Resultado resultado) {
        resultados.add(resultado);
        resultado.getCarrera().setCompletada(true);

        // Actualiza estadisticas
        ArrayList<Participante> podio = resultado.getPodio();
        ArrayList<Double> tiempos = resultado.getTiempos();

        for (int i = 0; i < podio.size() && i < 3; i++) {
            Participante p = podio.get(i);
            if (i == 0) { // Ganador
                p.incrementarPodios();
            }
            if (i < tiempos.size()) {
                p.agregarTiempo(tiempos.get(i));
            }
        }
    }

    public ArrayList<Carrera> getCarreras() {
        return carreras;
    }

    public void setCarreras(ArrayList<Carrera> carreras) {
        this.carreras = carreras;
    }

    public ArrayList<Resultado> getResultados() {
        return resultados;
    }

    public void setResultados(ArrayList<Resultado> resultados) {
        this.resultados = resultados;
    }

    public int getCantidadCarreras() {
        return carreras.size();
    }

    public int getCantidadResultados() {
        return resultados.size();
    }
}