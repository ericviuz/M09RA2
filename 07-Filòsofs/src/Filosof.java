import java.util.Random;

public class Filosof extends Thread{
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int comptadorGana = 0;
    Random rnd = new Random();

    public Filosof(String nom, Forquilla forquillaDreta, Forquilla forquillaEsquerra){
        super(nom);
        this.forquillaDreta=forquillaDreta;
        this.forquillaEsquerra=forquillaEsquerra;
    }

    public void menjar(){

        while (true) {   
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
            }
            if (!forquillaDreta.isEnUs()) {
                forquillaDreta.setEnUs(true);
                break;
            } else {
                forquillaEsquerra.setEnUs(false);
                try {
                    sleep(rnd.nextInt(501) + 500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        

            if (!forquillaDreta.isEnUs() && !forquillaEsquerra.isEnUs()) {
                forquillaDreta.setEnUs(true);
                forquillaEsquerra.setEnUs(true);
                comptadorGana = 0;
                System.out.println("menja");            
                try {
                    sleep(rnd.nextInt(501) + 500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                forquillaDreta.setEnUs(false);
                forquillaEsquerra.setEnUs(false);
            } else {
            try {
                sleep(rnd.nextInt(501) + 500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
                comptadorGana++;
            }
        }
    }
    public void pensar(){
        System.out.println("pensant");
        try {
            sleep(rnd.nextInt(1001) + 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        menjar();
        pensar();
    }
    
}
 