package controlador;

import modelo.Participante;
import java.util.ArrayList;

public class ControladorParticipante {
    private ArrayList<Participante> participantes;

    public ControladorParticipante() {
        this.participantes = new ArrayList<>();
    }

    // Agrega participante
    public boolean agregarParticipante(String nombre, int edad, String documento, int numeroPato) {
        // Verifica campos vacíos
        if (nombre.trim().isEmpty() || documento.trim().isEmpty()) {
            return false;
        }

        // Valida edad
        if (edad < 5 || edad > 100) {
            return false;
        }

        // Verifica que el documento no se repita
        if (buscarPorDocumento(documento) != null) {
            return false;
        }

        // Verifica que el numero del pato no se repita
        if (buscarPorNumeroPato(numeroPato) != null) {
            return false;
        }

        Participante nuevo = new Participante(nombre, edad, documento, numeroPato);
        participantes.add(nuevo);
        return true;
    }

    // participante por nombre
    public Participante buscarPorNombre(String nombre) {
        for (Participante p : participantes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    // participante por documento
    public Participante buscarPorDocumento(String documento) {
        for (Participante p : participantes) {
            if (p.getDocumento().equals(documento)) {
                return p;
            }
        }
        return null;
    }

    // participante por número de pato
    public Participante buscarPorNumeroPato(int numeroPato) {
        for (Participante p : participantes) {
            if (p.getNumeroPato() == numeroPato) {
                return p;
            }
        }
        return null;
    }

    // participantes por categoría
    public ArrayList<Participante> obtenerPorCategoria(String categoria) {
        ArrayList<Participante> resultado = new ArrayList<>();
        for (Participante p : participantes) {
            if (p.getCategoria().equals(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Eliminar participante
    public boolean eliminarParticipante(String documento) {
        Participante p = buscarPorDocumento(documento);
        if (p != null) {
            participantes.remove(p);
            return true;
        }
        return false;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public void setParticipantes(ArrayList<Participante> participantes) {
        this.participantes = participantes;
    }

    public int getCantidadParticipantes() {
        return participantes.size();
    }
}