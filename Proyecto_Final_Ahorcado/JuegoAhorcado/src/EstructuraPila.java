public class EstructuraPila {

    private NodoPila cima;

    public EstructuraPila() {
        cima = null;
    }

    public void apilar(char letra) {
        NodoPila nuevo = new NodoPila(letra);
        nuevo.setSiguiente(cima);
        cima = nuevo;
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
                System.out.print("*");
            }
            System.out.print(" ");

            if (letra == 'N') {
                System.out.print("Ñ");
                if (contiene('Ñ')) {
                    System.out.print("*");
                }
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}