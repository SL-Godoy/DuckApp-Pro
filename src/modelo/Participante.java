package modelo;

import java.io.Serializable;

public class Participante implements Serializable {
    private String nombre;
    private int edad;
    private String documento;
    private String categoria; // niño, joven, adulto
    private int numeroPato;
    private int podios;
    private double tiempoPromedio;
    private int carrerasCompletadas;
    public Participante(String nombre, int edad, String documento, int numeroPato) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
        this.numeroPato = numeroPato;
        this.categoria = determinarCategoria(edad);
        this.podios = 0;
        this.tiempoPromedio = 0.0;
        this.carrerasCompletadas = 0;
    }
    // Determina categoria según edad
    private String determinarCategoria(int edad) {
        if (edad < 13) {
            return "Niño";
        } else if (edad < 18) {
            return "Joven";
        } else {
            return "Adulto";
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
        this.categoria = determinarCategoria(edad);
    }
    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    public String getCategoria() {
        return categoria;
    }
    public int getNumeroPato() {
        return numeroPato;
    }

    public void setNumeroPato(int numeroPato) {
        this.numeroPato = numeroPato;
    }
    public int getPodios() {
        return podios;
    }

    public void setPodios(int podios) {
        this.podios = podios;
    }
    public void incrementarPodios() {
        this.podios++;
    }

    public double getTiempoPromedio() {
        return tiempoPromedio;
    }

    public void agregarTiempo(double tiempo) {
        double totalTiempo = tiempoPromedio * carrerasCompletadas;
        carrerasCompletadas++;
        tiempoPromedio = (totalTiempo + tiempo) / carrerasCompletadas;
    }

    public int getCarrerasCompletadas() {
        return carrerasCompletadas;
    }

    @Override
    public String toString() {
        return "Pato #" + numeroPato + " - " + nombre + " (" + categoria + ")";
    }
}