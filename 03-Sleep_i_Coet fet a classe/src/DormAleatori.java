import java.util.Random;

public class DormAleatori extends Thread {
    private final long tempsCreacio;

    public DormAleatori(String name) {
        super(name);
        this.tempsCreacio = System.currentTimeMillis();
    }

    @Override
    public void run() {
        Random rnd = new Random();
        for (int i = 0; i < 10; i++) {
            int ms = rnd.nextInt(1000); // 0 a 999 ms
            long total = System.currentTimeMillis() - tempsCreacio;

            System.out.printf("%-4s(%d) a dormir %4dms total %5dms%n", getName(), i, ms, total);

            try {
                Thread.sleep(ms);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        DormAleatori joan = new DormAleatori("Joan");
        DormAleatori pep = new DormAleatori("Pep");

        joan.start();
        pep.start();

        System.out.println("-- Fi de main -----------");
    }
}
