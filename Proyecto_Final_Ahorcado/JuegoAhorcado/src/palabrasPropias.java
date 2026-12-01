

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class palabrasPropias {

    private static final String NOMBRE_ARCHIVO = "PalabrasUsuario.txt";
    private final Path rutaArchivo;

    public palabrasPropias() throws IOException {
        this.rutaArchivo = Paths.get("src", NOMBRE_ARCHIVO);
        Files.write(
                rutaArchivo,
                new byte[0],
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    public void agregarPalabra(String palabra) throws IOException {
        String palabraLimpia = palabra.trim();
        if (palabraLimpia.isEmpty()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía.");
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                rutaArchivo,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {
            escritor.write(palabraLimpia);
            escritor.newLine();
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

        int posicionAleatoria =
                ThreadLocalRandom.current().nextInt(palabras.length);

        return palabras[posicionAleatoria];
    }

    private String[] cargarPalabras() throws IOException {

        int cantidad = contarPalabras();
        String[] palabras = new String[cantidad];

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo,
                StandardCharsets.UTF_8)) {

            String linea;
            int posicion = 0;

            while ((linea = lector.readLine()) != null) {
                String palabra = linea.trim();

                if (!palabra.isEmpty()) {
                    palabras[posicion] =
                            palabra.toUpperCase(Locale.ROOT);

                    posicion++;
                }
            }
        }

        return palabras;
    }

    private int contarPalabras() throws IOException {

        int cantidad = 0;

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo,
                StandardCharsets.UTF_8)) {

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