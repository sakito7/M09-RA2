

public class Associacio {
    private final int numSocis = 1000;
    private Soci[] socis;
    Compte comp = Compte.getIstance();
    
    public Associacio() {
        socis = new Soci[numSocis];
    }

    public void iniciaCompteTempsSocis() {
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void esperaPeriodeSocis() {
        for (Soci soci : socis) {
            try {
                soci.join();
            } catch (InterruptedException ex) {
                System.getLogger(Associacio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    public void mostraBalancComptes() {
        System.out.println(comp);
    }


    public static void main(String[] args) {
        Associacio aso = new Associacio();

        aso.iniciaCompteTempsSocis();

        for (Soci soci : aso.socis) {
            soci.start();
        }

        aso.esperaPeriodeSocis();
        aso.mostraBalancComptes();
    }
    
}
