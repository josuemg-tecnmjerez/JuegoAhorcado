public class EstructuraPila {
    public static final String ROJO = "\u001B[31m"; 
    public static final String RESET = "\u001B[0m";

    private NodoPila cima;
    private char[] letrasDisponibles = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
        'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
    };

    public EstructuraPila() {
        cima = null;
    }

    public void apilar(char letra) {
        NodoPila nuevo = new NodoPila(letra);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public boolean registrarLetra(char letra) {
        int posicion = buscarLetraDisponible(letra);

        if (posicion == -1) {
            return false;
        }

        letrasDisponibles[posicion] = '\0';
        apilar(letra);
        return true;
    }

    private int buscarLetraDisponible(char letra) {
        int posicion = 0;

        while (posicion < letrasDisponibles.length) {
            if (letrasDisponibles[posicion] == letra) {
                return posicion;
            }

            posicion++;
        }

        return -1;
    }

    public boolean contiene(char letra) {
        NodoPila actual = cima;

        while (actual != null) {
            if (actual.getLetra() == letra) {
                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }

    public void mostrarLetras() {
        NodoPila actual = cima;

        if (actual == null) {
            System.out.println("Ninguna");
        } else {
            while (actual != null) {
                System.out.print(actual.getLetra() + " ");
                actual = actual.getSiguiente();
            }

            System.out.println();
        }
    }

    public void mostrarAlfabeto() {
        for (char letra = 'A'; letra <= 'Z'; letra++) {
            System.out.print(letra);
            if (contiene(letra)) {
                System.out.print(ROJO+ "*" + RESET);
            }
            System.out.print(" ");

            if (letra == 'N') {
                System.out.print("Ñ");
                if (contiene('Ñ')) {
                    System.out.print(ROJO + "*" + RESET);
                }
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}