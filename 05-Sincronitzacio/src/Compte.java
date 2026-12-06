public class Compte {
    private static Compte compte = new Compte();
    private static float saldo;

    public Compte() {
        saldo = 0;
    }
    
    public Compte(float saldo) {
        this.saldo = saldo;
    }

    public static Compte getIstance() {
        return compte;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return saldo + "\u20AC";
    }

}
