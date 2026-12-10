import java.util.Random;

public class Assistent extends Thread {
    private Esdeveniment esdeveniment;

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment=esdeveniment;
    } 

    @Override
    public void run() {
        Random rnd = new Random();
        while (true) {
            if(rnd.nextInt() % 2 == 0) {
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }
            try{
                sleep(rnd.nextLong(1000) + 1);
            } catch(InterruptedException e) {
                e.getMessage();
            }
        }
    }
}
