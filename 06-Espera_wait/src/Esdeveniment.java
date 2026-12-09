import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> assistents;
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        this.assistents = new ArrayList<>();
        this.placesDisponibles = placesMaximes;
    }

    public void ferReserva(Assistent assistent) {
        synchronized (this) {
            while (placesDisponibles==0) {
                try {
                    wait();
                } catch (InterruptedException ex) {
                    System.getLogger(Esdeveniment.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
            placesDisponibles-=1;
            assistents.add(assistent);
            System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
        }
        
    }

    public void cancelaReserva(Assistent assistent) {
        synchronized (this) {
            if (assistents.contains(assistent)) {
                placesDisponibles+=1;
                assistents.remove(assistent);
                System.out.println(assistent.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
                notifyAll();
            } else {
                System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
            }
        }
    }
}
