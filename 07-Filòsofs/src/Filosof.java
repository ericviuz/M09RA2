import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int comptadorGana = 0;
    private final Random rnd = new Random();

    public Filosof(String nom, Forquilla forquillaDreta, Forquilla forquillaEsquerra) {
        super(nom);
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void menjar() {
        while (!isInterrupted()) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra "
                        + forquillaEsquerra.getNumForquilla());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta "
                            + forquillaDreta.getNumForquilla());
                    comptadorGana = 0;
                    System.out.println("Filòsof: " + getName() + " menja");
                    if (esperar(1000, 1001)) {
                        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    }
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    return;
                }

                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra("
                        + forquillaEsquerra.getNumForquilla() + ") i espera (dreta ocupada)");
            } else {
                System.out.println("Filòsof: " + getName() + " espera (esquerra ocupada)");
            }

            comptadorGana++;
            System.out.println("Filòsof: " + getName() + " gana=" + comptadorGana);
            if (!esperar(500, 501)) {
                return;
            }
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 1001);
    }

    private boolean esperar(int tempsMinim, int rang) {
        try {
            sleep(tempsMinim + rnd.nextInt(rang));
            return true;
        } catch (InterruptedException e) {
            interrupt();
            return false;
        }
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            menjar();
            if (!isInterrupted()) {
                pensar();
            }
        }
    }
}
 