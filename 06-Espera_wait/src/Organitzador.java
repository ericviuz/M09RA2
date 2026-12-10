
public class Organitzador {
    public static void main(String[] args) {
        Esdeveniment es = new Esdeveniment(5);
        Assistent[] asistentes = new Assistent[10];
        for (int i = 0; i < 10; i++) {
            asistentes[i] = new Assistent("Assistent-" + i, es);
        }
        for (int i = 0; i < asistentes.length; i++) {
            asistentes[i].start();
        }
    } 
}
 