import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class EliminarPalabras {

    private final String rutaArchivo;

    public EliminarPalabras() {
        this("palabras.txt");
    }

    public EliminarPalabras(String nombreArchivo) {
        this.rutaArchivo = "JuegoAhorcado/src/" + nombreArchivo;
    }

    public void eliminarTodas() throws IOException {
        try (PrintWriter escritor = new PrintWriter(
                new FileWriter(rutaArchivo))) {
        }
    }
}
