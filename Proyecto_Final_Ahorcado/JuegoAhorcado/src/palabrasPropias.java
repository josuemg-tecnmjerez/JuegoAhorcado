

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.Random;

public class palabrasPropias {

    private static final String NOMBRE_ARCHIVO = "palabras.txt";
    private final Path rutaArchivo;

    public palabrasPropias() throws IOException {
        this(NOMBRE_ARCHIVO);
    }

    public palabrasPropias(String nombreArchivo) throws IOException {
        this.rutaArchivo = RutasArchivos.resolver(nombreArchivo);
        File archivo = rutaArchivo.toFile();

        if (!archivo.exists()) {
            archivo.createNewFile();
        }
    }

    public void agregarPalabra(String palabra) throws IOException {
        String palabraLimpia = palabra.trim();
        if (palabraLimpia.isEmpty()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía.");
        }

        String[] palabrasAnteriores = cargarPalabrasParaOrdenar();
        String[] palabras = new String[palabrasAnteriores.length + 1];

        for (int i = 0; i < palabrasAnteriores.length; i++) {
            palabras[i] = palabrasAnteriores[i];
        }

        palabras[palabras.length - 1] = palabraLimpia;

        ordenarMezclaNatural(palabras);
        guardarPalabras(palabras);
    }

    private void ordenarMezclaNatural(String[] palabras) {
        int cantidad = palabras.length;

        if (cantidad < 2) {
            return;
        }

        String[] auxiliar = new String[cantidad];
        boolean hayVariasCorridas = true;

        while (hayVariasCorridas) {
            int inicio = 0;
            int cantidadCorridas = 0;

            while (inicio < cantidad) {
                int finPrimera = inicio;

                while (finPrimera + 1 < cantidad
                        && palabras[finPrimera].compareToIgnoreCase(
                                palabras[finPrimera + 1]) <= 0) {
                    finPrimera++;
                }

                int inicioSegunda = finPrimera + 1;

                if (inicioSegunda == cantidad) {
                    for (int i = inicio; i < cantidad; i++) {
                        auxiliar[i] = palabras[i];
                    }
                    cantidadCorridas++;
                    inicio = cantidad;
                } else {
                    int finSegunda = inicioSegunda;

                    while (finSegunda + 1 < cantidad
                            && palabras[finSegunda].compareToIgnoreCase(
                                    palabras[finSegunda + 1]) <= 0) {
                        finSegunda++;
                    }

                    mezclarCorridas(
                            palabras,
                            auxiliar,
                            inicio,
                            finPrimera,
                            finSegunda
                    );

                    cantidadCorridas++;
                    inicio = finSegunda + 1;
                }
            }

            for (int i = 0; i < cantidad; i++) {
                palabras[i] = auxiliar[i];
            }

            if (cantidadCorridas == 1) {
                hayVariasCorridas = false;
            }
        }
    }

    private void mezclarCorridas(
            String[] palabras,
            String[] auxiliar,
            int inicio,
            int finPrimera,
            int finSegunda) {

        int posicionPrimera = inicio;
        int posicionSegunda = finPrimera + 1;
        int posicionAuxiliar = inicio;

        while (posicionPrimera <= finPrimera
                && posicionSegunda <= finSegunda) {
            if (palabras[posicionPrimera].compareToIgnoreCase(
                    palabras[posicionSegunda]) <= 0) {
                auxiliar[posicionAuxiliar] = palabras[posicionPrimera];
                posicionPrimera++;
            } else {
                auxiliar[posicionAuxiliar] = palabras[posicionSegunda];
                posicionSegunda++;
            }
            posicionAuxiliar++;
        }

        while (posicionPrimera <= finPrimera) {
            auxiliar[posicionAuxiliar] = palabras[posicionPrimera];
            posicionPrimera++;
            posicionAuxiliar++;
        }

        while (posicionSegunda <= finSegunda) {
            auxiliar[posicionAuxiliar] = palabras[posicionSegunda];
            posicionSegunda++;
            posicionAuxiliar++;
        }
    }

    private void guardarPalabras(String[] palabras) throws IOException {
        try (PrintWriter escritor = new PrintWriter(
                new FileWriter(rutaArchivo.toFile()))) {
            for (int i = 0; i < palabras.length; i++) {
                escritor.println(palabras[i]);
            }
        }
    }

    public void leerArchivo() {
        try {
            String[] palabras = cargarPalabras();

            for (int i = 0; i < palabras.length; i++) {
                System.out.println(palabras[i]);
            }

        } catch (IOException e) {
            System.out.println("No se puede leer el archivo.😰✋");
            System.out.println("El error fue: " + e.getMessage());
        }
    }

    public String elegirPalabra() throws IOException {
        String[] palabras = cargarPalabras();

        if (palabras.length == 0) {
            throw new IllegalStateException(
                    "El archivo de palabras está vacío."
            );
        }

        Random aleatorio = new Random();
        int posicionAleatoria = aleatorio.nextInt(palabras.length);

        return palabras[posicionAleatoria];
    }

    private String[] cargarPalabras() throws IOException {

        int cantidad = contarPalabras();
        String[] palabras = new String[cantidad];

        try (BufferedReader lector = new BufferedReader(
                new FileReader(rutaArchivo.toFile()))) {

            String linea;
            int posicion = 0;

            while ((linea = lector.readLine()) != null) {
                String palabra = linea.trim();

                if (!palabra.isEmpty()) {
                    palabras[posicion] =
                            palabra.toUpperCase();

                    posicion++;
                }
            }
        }

        return palabras;
    }

    private String[] cargarPalabrasParaOrdenar() throws IOException {
        int cantidad = contarPalabras();
        String[] palabras = new String[cantidad];

        try (BufferedReader lector = new BufferedReader(
                new FileReader(rutaArchivo.toFile()))) {
            String linea;
            int posicion = 0;

            while ((linea = lector.readLine()) != null) {
                String palabra = linea.trim();

                if (!palabra.isEmpty()) {
                    palabras[posicion] = palabra;
                    posicion++;
                }
            }
        }

        return palabras;
    }

    private int contarPalabras() throws IOException {

        int cantidad = 0;

        try (BufferedReader lector = new BufferedReader(
                new FileReader(rutaArchivo.toFile()))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    cantidad++;
                }
            }
        }

        return cantidad;
    }

    public String getNombreArchivo() {
        return rutaArchivo.toString();
    }
}