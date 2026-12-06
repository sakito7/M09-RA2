import java.util.Random;

public class Soci extends Thread {
    private final Compte compte = Compte.getIstance();
    private final double aportacio = 10f;
    private final int esperaMax = 100;
    private Random random = new Random();
    private final int maxAnys = 10;

    public Soci() {
        
    }

    public Compte getCompte() {
        return compte;
    }

    public void setRandom(Random random) {
        this.random = random;
    }

    @Override
    public void run() {
        for (int i = 0; i < maxAnys; i++) {
            for (int j = 1; j < 13; j++) {
                synchronized (compte) {
                    if (i == 0 || i%2 == 0) {
                        compte.setSaldo(compte.getSaldo() + 10);
                    } else {
                        compte.setSaldo(compte.getSaldo() -10);
                    }
                }

                try {
                    Thread.sleep(random.nextInt(esperaMax));
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
        }
    }
}
