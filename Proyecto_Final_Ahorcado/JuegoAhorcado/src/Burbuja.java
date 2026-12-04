public class Burbuja{

    public static void burbuja(String[] letrasUsadas, int contador) {
        for (int i = 0; i < contador - 1; i++) {
            for (int j = 0; j < contador - i - 1; j++) {
                if (letrasUsadas[j].compareTo(letrasUsadas[j + 1]) > 0) {
                    String temporal = letrasUsadas[j];
                    letrasUsadas[j] = letrasUsadas[j + 1];
                    letrasUsadas[j + 1] = temporal;
                }
            }
        }
    }}