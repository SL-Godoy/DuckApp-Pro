package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Carrera implements Serializable {
    private String nombre;
    private String categoria;
    private Date fecha;
    private ArrayList<Participante> participantes;
    private boolean completada;

    public Carrera(String nombre, String categoria, Date fecha) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.fecha = fecha;
        this.participantes = new ArrayList<>();
        this.completada = false;
    }

    // Agrega participante si cumple con la categoría
    public boolean agregarParticipante(Participante p) {
        if (p.getCategoria().equals(this.categoria)) {
            participantes.add(p);
            return true;
        }
        return false;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    @Override
    public String toString() {
        return nombre + " - " + categoria + " (" + participantes.size() + " patos)";
    }
}