import java.util.Random;

public class Motor extends Thread {
    private int potenciaObjetivo = 0;
    private int potenciaActual = 0;
    private boolean motorEnMarcha = true;
    private boolean apagar = false;

    public Motor(String nombre) {
        super(nombre);
    }

    public void setPotencia(int p) {
        potenciaObjetivo = p;
        if (p == 0) {
            apagar = true;
        }
    }

    @Override
    public void run() {
        Random rnd = new Random();

        while (motorEnMarcha) {
            try {
                Thread.sleep(1000 + rnd.nextInt(1001));
            } catch (InterruptedException e) {
                return;
            }

            int objetivo = potenciaObjetivo;

            if (potenciaActual != objetivo) {
                String accion;

                if (potenciaActual < objetivo) {
                    potenciaActual++;
                    accion = "Incre.";
                } else {
                    potenciaActual--;
                    accion = "Decre.";
                }

                if (potenciaActual == objetivo) {
                    accion = "FerRes";
                }

                System.out.printf("%s: %s Objectiu: %d Actual: %d%n",
                        getName(), accion, objetivo, potenciaActual);
            }

            if (apagar && potenciaActual == 0) {
                motorEnMarcha = false;
            }
        }
    }
}