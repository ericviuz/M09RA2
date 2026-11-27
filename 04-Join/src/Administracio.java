public class Administracio {
    private int num_poblacio_activa = 50;
    private Treballador[] poblacio_activa = new Treballador[num_poblacio_activa];

    public Administracio() {
        for (int i = 0; i < poblacio_activa.length; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000, 20, 65);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Administracio ad = new  Administracio();
        for (Treballador ciutada : ad.poblacio_activa) {
            ciutada.start();
        }

        for (Treballador ciutada : ad.poblacio_activa) {
            ciutada.join();
        }

        for (Treballador ciutada : ad.poblacio_activa) {
            System.out.println(ciutada);
        }
    
    }


}
