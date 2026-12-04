import java.util.Random;

public class Soci extends Thread{
    private Compte compte = Compte.getInstancia();
    private final float APORTACIO = 10f; 
    private int esperaMax = 100;
    private Random rnd;
    private int maxAnys = 10;

    public Soci(String nom){
        super(nom);
        this.rnd = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int i = 0; i < maxAnys; i++) {
            for (int j = 1; j < 13; j++) {
                synchronized (compte) {
                    if (i%2 == 0) {
                        compte.setSaldo(compte.getSaldo() + 10);
                    } else {
                        compte.setSaldo(compte.getSaldo() - 10);
                    }
                }
                try {
                    sleep(rnd.nextInt(esperaMax) + 1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

            }
        }
    } 

}
