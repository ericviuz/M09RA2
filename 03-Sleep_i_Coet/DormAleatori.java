import java.util.Random;
import java.util.random.*;

public class DormAleatori extends Thread {
    private long instanteCreacio;

    public DormAleatori(String nombre) {
        super(nombre);
        instanteCreacio = System.nanoTime();
    }

    @Override 
    public void run(){
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int interval_aleatori = random.nextInt(1000) + 1;
            long totalMs = (System.nanoTime() - instanteCreacio) / 1_000_000;
            System.out.printf("%-4s(%d) a dormir %3dms total %5d%n", getName(), i, interval_aleatori, totalMs);
            try {
                Thread.sleep(interval_aleatori);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
System.out.println("-- Fi del main --------------");
        DormAleatori f1 = new DormAleatori("Joan");
        DormAleatori f2 = new DormAleatori("Pep");
        f1.start();
        f2.start();

    
    }


}
