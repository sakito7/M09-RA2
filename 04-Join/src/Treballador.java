public class Treballador extends Thread {
    private float souAnualBrut;
    private int edatIniciTreball;
    private int edatFiTreball;
    private int edatActual;
    private float cobrat;

    public Treballador(float souAnualBrut, int edatIniciTreball, int edatFiTreball, String nom) {
        this.souAnualBrut = souAnualBrut;
        this.edatIniciTreball = edatIniciTreball;
        this.edatFiTreball = edatFiTreball;
        super(nom);
        this.edatActual = 0;
        this.cobrat = 0.0f;
    }

    public float getCobrat() {
        return cobrat;
    }

    public int getEdatActual() {
        return edatActual;
    }

    public int getEdatFiTreball() {
        return edatFiTreball;
    }

    public int getEdatIniciTreball() {
        return edatIniciTreball;
    }

    public float getSouAnualBrut() {
        return souAnualBrut;
    }

    public void setCobrat(float cobrat) {
        this.cobrat = cobrat;
    }

    public void setEdatActual(int edatActual) {
        this.edatActual = edatActual;
    }

    public void setEdatFiTreball(int edatFiTreball) {
        this.edatFiTreball = edatFiTreball;
    }

    public void setEdatIniciTreball(int edatIniciTreball) {
        this.edatIniciTreball = edatIniciTreball;
    }

    public void setSouAnualBrut(float souAnualBrut) {
        this.souAnualBrut = souAnualBrut;
    }

    public void cobra() {
        cobrat += (souAnualBrut/12);
    }

    public void pagaImpostos() {
        cobrat -= (souAnualBrut /12) * 24/100;
    }

    @Override
    public void run() {
        for (edatActual = 0; edatActual < edatFiTreball; edatActual++) {
            if (edatActual >= edatIniciTreball) {
                for (int i = 0; i < 12; i++) {
                    cobra();
                    pagaImpostos();
                }
            }
        }
    }

    @Override
    public String toString() {
        return String.format("%-10s -> edat: %d / total: %.2f", super.getName(), edatActual, cobrat);
    }
}
