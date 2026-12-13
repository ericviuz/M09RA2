public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        if (numFilosofs < 2) {
            throw new IllegalArgumentException("La taula necessita almenys dos filòsofs");
        }

        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }
        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof("fil" + i, forquilles[(i + 1) % numFilosofs], forquilles[i]);
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            System.out.println("Comensal:" + comensals[i].getName()
                    + " esq:" + forquilles[i].getNumForquilla()
                    + " dret:" + forquilles[(i + 1) % forquilles.length].getNumForquilla());
        }
    }

    public void cridarATaula() {
        for (Filosof comensal : comensals) {
            comensal.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }
}
 