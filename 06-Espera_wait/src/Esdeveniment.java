import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> assistents;
    private int placesDisponibles; 

    public Esdeveniment(int placesMaximes) {
        this.assistents = new ArrayList<>();
        this.placesDisponibles = placesMaximes;
    }

    public synchronized void ferReserva(Assistent assistent) {
        while (placesDisponibles==0) {
            try{
                wait();
            } catch(InterruptedException e) {
                e.getMessage();
            }
        }
        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(Thread.currentThread().getName()
                + " ha afegit una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        if (assistents.contains(assistent)) {
            assistents.remove(assistent);
        }
        placesDisponibles++;
        System.out.println(Thread.currentThread().getName()
                + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
    }
}
