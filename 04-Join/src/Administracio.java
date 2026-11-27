public class Administracio {
    private static final int NUM_POBLACIO_ACTIVA = 50;
    private final Treballador[] poblacio = new Treballador[NUM_POBLACIO_ACTIVA];

    public Administracio(){
        for (int i = 0; i < poblacio.length; i++) {
            poblacio[i] = new Treballador(25000, 20, 65, "Ciutadà-" + i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Administracio ad = new Administracio();

        for (Treballador ciutada : ad.poblacio) {
            ciutada.start();
        }

        for (Treballador ciutada : ad.poblacio) {
            ciutada.join();
        }

        for (Treballador ciutada : ad.poblacio) {
            System.out.println(ciutada);
        }
    }
}
