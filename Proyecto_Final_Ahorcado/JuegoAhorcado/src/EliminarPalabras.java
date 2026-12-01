import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class EliminarPalabras {

    private static final Path RUTA_ARCHIVO =
            Paths.get("JuegoAhorcado", "src", "palabras.txt");

    public void eliminarTodas() throws IOException {
        Files.write(
                RUTA_ARCHIVO,
                new byte[0],
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }
}
