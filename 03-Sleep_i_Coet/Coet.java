import java.util.Scanner;

public class Coet {
    private final Motor[] motores = new Motor[4];

    public Coet() {
        for (int i = 0; i < motores.length; i++) {
            motores[i] = new Motor("Motor " + i);
        }
    }

    public void arranca() {
        for (Motor motor : motores) {
            motor.start();
        }
    }

    public void passaAPotencia(int p) {
        if (p < 0 || p > 10) {
            System.out.println("Error: la potència ha d'estar entre 0 i 10.");
            return;
        }

        System.out.printf("Passant a potència %d%n", p);
        for (Motor motor : motores) {
            motor.setPotencia(p);
        }
    }

    public static void main(String[] args) {
        Coet coet = new Coet();
        coet.arranca();

        try (Scanner sc = new Scanner(System.in)) {
            int p;
            do {
                p = sc.nextInt();
                coet.passaAPotencia(p);
            } while (p != 0);
        }
    }
}