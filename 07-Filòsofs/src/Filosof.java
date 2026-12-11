import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private final Random rnd = new Random();

    public Filosof(String nom) {
        super(nom);
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void esperar(int minMs, int maxMs) {
        try {
            sleep(minMs + rnd.nextInt(maxMs - minMs + 1));
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    break;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    gana++;
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    esperar(500, 1000);
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + getName() + " no pot menjar (esquerra ocupada)");
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                esperar(500, 1000);
            }
        }

        System.out.println("Filòsof: " + getName() + " menja");
        esperar(1000, 2000);
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");

        gana = 0;
        forquillaDreta.setEnUs(false);
        forquillaEsquerra.setEnUs(false);
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 2000);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            menjar();
            pensar();
        }
    }
}
