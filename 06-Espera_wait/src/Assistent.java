import java.util.Random;

public class Assistent extends Thread {
    private String nom;
    private Esdeveniment esdeveniment;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.nom = nom;
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        Random rnd = new Random();
        while (true) {
            float numAleatori = rnd.nextFloat();
            
            if (numAleatori >= 0.5) {
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }

            try {
                sleep(rnd.nextInt(1001));
            } catch (InterruptedException ex) {
                System.getLogger(Assistent.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}
