public class Compte {
    private static final Compte instancia = new Compte();
    
    private static float saldo = 0f;

    private Compte() {

    }

    public static Compte getInstancia() {
        return instancia;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }


}
