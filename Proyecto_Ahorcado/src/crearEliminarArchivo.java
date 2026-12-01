import java.io.File;

public class crearEliminarArchivo {
        File archivo = new File("palabras.txt");

    if (archivo.delete()) {
    System.out.println("Archivo eliminado");
} else {
    System.out.println("No se pudo eliminar");
}

}

