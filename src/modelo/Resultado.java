package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
public class Resultado implements Serializable {
    private Carrera carrera;
    private ArrayList<Participante> podio; // posiciones 1, 2, 3
    private Date fechaCarrera;
    private ArrayList<Double> tiempos; // tiempos de cada participante
    public Resultado(Carrera carrera) {
        this.carrera = carrera;
        this.podio = new ArrayList<>();
        this.fechaCarrera = new Date();
        this.tiempos = new ArrayList<>();
    }
    public void agregarAlPodio(Participante p, double tiempo) {
        if (podio.size() < 3) {
            podio.add(p);
            tiempos.add(tiempo);
        }
    }
    public Carrera getCarrera() {
        return carrera;
    }
    public ArrayList<Participante> getPodio() {
        return podio;
    }
    public Date getFechaCarrera() {
        return fechaCarrera;
    }
    public ArrayList<Double> getTiempos() {
        return tiempos;
    }
    public Participante getGanador() {
        if (podio.size() > 0) {
            return podio.get(0);
        }
        return null;
    }
    public double getTiempoGanador() {
        if (tiempos.size() > 0) {
            return tiempos.get(0);
        }
        return 0.0;
    }
    @Override
    public String toString() {
        if (podio.size() > 0) {
            return carrera.getNombre() + " - Ganador: " + podio.get(0).getNombre();
        }
        return carrera.getNombre() + " - Sin resultados";
    }
}