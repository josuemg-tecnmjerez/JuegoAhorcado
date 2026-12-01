public class oportunidades {
    private int vidas = 10;
    private int muertes = 0;

    public int getvidas() {
        return vidas;
    }

    public int getmuertes() {
        return muertes;
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
            muertes++;
        }
    }
}
