import java.util.Random;

public class Motor extends Thread {
    private int potencia;
    private volatile int potenciaConseguir;
    private volatile boolean enMarxa;

    public Motor(int id) {
        super("Motor " + id);
        this.potencia = 0;
        this.potenciaConseguir = 0;
        this.enMarxa = false;
    }

    public void setPotencia(int p) {
        this.potenciaConseguir = p;
        this.enMarxa = true;
    }

    @Override
    public void run() {
        Random rnd = new Random();

        while (true) {
            if (potencia != potenciaConseguir) {
                try {
                    Thread.sleep(1000 + rnd.nextInt(1001));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                if (potencia < potenciaConseguir) {
                    potencia++;
                } else if (potencia > potenciaConseguir) {
                    potencia--;
                }

                String estat;
                if (potencia < potenciaConseguir) {
                    estat = "Incre.";
                } else if (potencia > potenciaConseguir) {
                    estat = "Decre.";
                } else {
                    estat = "FerRes";
                }

                System.out.println(getName() + ": " + estat + " Objectiu: " + potenciaConseguir + " Actual: " + potencia);
            } else {
                if (enMarxa && potenciaConseguir == 0) {
                    break;
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
