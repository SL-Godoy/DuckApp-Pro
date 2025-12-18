package util;

import modelo.Participante;
import modelo.Carrera;
import modelo.Resultado;
import java.io.*;
import java.util.ArrayList;

public class Persistencia {
    private static final String RUTA_PARTICIPANTES = "datos/participantes.dat";
    private static final String RUTA_CARRERAS = "datos/carreras.dat";
    private static final String RUTA_RESULTADOS = "datos/resultados.dat";

    // Guarda participantes
    public static void guardarParticipantes(ArrayList<Participante> participantes) {
        try {
            // Crea directorio
            File directorio = new File("datos");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            FileOutputStream fos = new FileOutputStream(RUTA_PARTICIPANTES);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(participantes);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.err.println("Error al guardar participantes: " + e.getMessage());
        }
    }

    // Carga participantes
    @SuppressWarnings("unchecked")
    public static ArrayList<Participante> cargarParticipantes() {
        try {
            File archivo = new File(RUTA_PARTICIPANTES);
            if (!archivo.exists()) {
                return new ArrayList<>();
            }

            FileInputStream fis = new FileInputStream(RUTA_PARTICIPANTES);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<Participante> participantes = (ArrayList<Participante>) ois.readObject();
            ois.close();
            fis.close();
            return participantes;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar participantes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Guarda carreras
    public static void guardarCarreras(ArrayList<Carrera> carreras) {
        try {
            File directorio = new File("datos");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            FileOutputStream fos = new FileOutputStream(RUTA_CARRERAS);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(carreras);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.err.println("Error al guardar carreras: " + e.getMessage());
        }
    }

    // Carga carreras
    @SuppressWarnings("unchecked")
    public static ArrayList<Carrera> cargarCarreras() {
        try {
            File archivo = new File(RUTA_CARRERAS);
            if (!archivo.exists()) {
                return new ArrayList<>();
            }

            FileInputStream fis = new FileInputStream(RUTA_CARRERAS);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<Carrera> carreras = (ArrayList<Carrera>) ois.readObject();
            ois.close();
            fis.close();
            return carreras;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar carreras: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Guarda resultados
    public static void guardarResultados(ArrayList<Resultado> resultados) {
        try {
            File directorio = new File("datos");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            FileOutputStream fos = new FileOutputStream(RUTA_RESULTADOS);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(resultados);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.err.println("Error al guardar resultados: " + e.getMessage());
        }
    }

    // Carga resultados
    @SuppressWarnings("unchecked")
    public static ArrayList<Resultado> cargarResultados() {
        try {
            File archivo = new File(RUTA_RESULTADOS);
            if (!archivo.exists()) {
                return new ArrayList<>();
            }

            FileInputStream fis = new FileInputStream(RUTA_RESULTADOS);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<Resultado> resultados = (ArrayList<Resultado>) ois.readObject();
            ois.close();
            fis.close();
            return resultados;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar resultados: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}