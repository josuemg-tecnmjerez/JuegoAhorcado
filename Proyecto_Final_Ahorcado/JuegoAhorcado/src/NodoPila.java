public class NodoPila {

    private char letra;
    private NodoPila siguiente;

    public NodoPila(char letra) {
        this.letra = letra;
        this.siguiente = null;
    }

    public char getLetra() {
        return letra;
    }

    public NodoPila getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPila siguiente) {
        this.siguiente = siguiente;
    }
}
