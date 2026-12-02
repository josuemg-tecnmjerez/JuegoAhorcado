import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class ArchivoPalabras {
    File archivo = new File("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/PalabrasJuegoAhorcado.txt");
    File archivo1 = new File("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabras.txt");
    File archivo2 = new File("/home/josue/Documentos/PROYECTOFINAL_PROGRAMACION/Proyecto_Final_Ahorcado/JuegoAhorcado/src/palabrasPropias.txt");
    

    private final String nombreArchivo;

    public ArchivoPalabras(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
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

        Path rutaArchivo = RutasArchivos.resolver(nombreArchivo);
        int cantidad = contarPalabras(rutaArchivo);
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

    private int contarPalabras(Path rutaArchivo) throws IOException {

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
        return nombreArchivo;
    }
}