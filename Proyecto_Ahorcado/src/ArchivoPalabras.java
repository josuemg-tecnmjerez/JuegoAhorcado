
import java.io.*;

public class ArchivoPalabras {

    public void leerArchivo() {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("palabras.txt"));

            String linea;

            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer archivo");
        }
    }


public void agregarPalabra(String palabra) {

    try {

        FileWriter fw = new FileWriter("palabras.txt", true);

        PrintWriter pw = new PrintWriter(fw);

        pw.println(palabra.toUpperCase());

        pw.close();

    } catch(IOException e) {
        System.out.println("Error");
    }
    
}
}