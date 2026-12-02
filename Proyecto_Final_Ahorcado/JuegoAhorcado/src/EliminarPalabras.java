import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;

public class EliminarPalabras {

    private final Path rutaArchivo;

    public EliminarPalabras() throws IOException {
        this("palabras.txt");
    }

    public EliminarPalabras(String nombreArchivo) throws IOException {
        this.rutaArchivo = RutasArchivos.resolver(nombreArchivo);
    }

    public void eliminarTodas() throws IOException {
        try (PrintWriter escritor = new PrintWriter(
                new FileWriter(rutaArchivo.toFile()))) {
        }
    }
}
