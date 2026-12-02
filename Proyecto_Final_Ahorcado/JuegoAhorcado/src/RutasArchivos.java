import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.util.ArrayList;
import java.util.List;

final class RutasArchivos {

    private RutasArchivos() {
    }

    static Path resolver(String nombreArchivo) throws IOException {
        Path ruta = Paths.get(nombreArchivo);
        if (ruta.isAbsolute()) {
            return ruta;
        }

        Path directorioTrabajo = Paths.get("").toAbsolutePath();
        List<Path> directoriosFuentes = new ArrayList<>();
        directoriosFuentes.add(directorioTrabajo.resolve("src"));

        CodeSource codeSource = RutasArchivos.class.getProtectionDomain()
                .getCodeSource();
        if (codeSource == null) {
            throw new IOException("No se pudo determinar la ubicación del proyecto.");
        }

        Path directorioClases;
        try {
            directorioClases = Paths.get(codeSource.getLocation().toURI());
        } catch (URISyntaxException e) {
            throw new IOException("No se pudo determinar la ubicación del proyecto.", e);
        }

        directoriosFuentes.add(directorioClases.resolve("src"));
        if (directorioClases.getParent() != null) {
            directoriosFuentes.add(directorioClases.getParent().resolve("src"));
        }
        directoriosFuentes.add(
                directorioTrabajo.resolve(Paths.get("JuegoAhorcado", "src")));

        for (Path directorioFuentes : directoriosFuentes) {
            Path candidato = directorioFuentes.resolve(ruta).normalize();
            if (Files.exists(candidato)) {
                return candidato;
            }
        }

        for (Path directorioFuentes : directoriosFuentes) {
            if (Files.isDirectory(directorioFuentes)) {
                return directorioFuentes.resolve(ruta).normalize();
            }
        }

        throw new IOException("No se encontró la carpeta src del proyecto.");
    }
}
