public class Associacio {
    private  static int numSocis = 100;
    private static Soci[] socis;


    public Associacio(){
    }

    public void IniciaCompteTempsSocis(){
        socis = new Soci[numSocis];
        for (int i = 0; i < socis.length; i++) {
            socis[i] = new Soci("Soci " + i);
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException{
        for (int i = 0; i < socis.length; i++) {
            socis[i].join();
        }
    }

    public void mostraBalancComptes(){
        Compte c = Compte.getInstancia();
        System.out.println(c.getSaldo());
    }

    public static void main(String[] args) {
        Associacio a = new Associacio();
        a.IniciaCompteTempsSocis();
        try {
            a.esperaPeriodeSocis();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        a.mostraBalancComptes();
        

    }

}
