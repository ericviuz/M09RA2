import java.util.Random;

public class Treballador extends Thread {
    private float sou_aunal_brut;
    private int edat_inicial_treball;
    private int edat_fi_treball;
    private int edat_actual;
    private float cobrat;
    private Random rnd;

    public Treballador(String nombre, float sou_aunal_brut, int edat_inicial_treball, int edat_fi_treball){
        super(nombre);
        this.sou_aunal_brut=sou_aunal_brut;
        this.edat_inicial_treball=edat_inicial_treball;
        this.edat_fi_treball=edat_fi_treball;
        edat_actual =0;
    }

    public void cobra() {
        cobrat += sou_aunal_brut/12;
    }

    public void pagaImpostos() {
        cobrat -= ((sou_aunal_brut/12) * 24) /100;
    }

    @Override 
    public void run() {
        for (int edat_actual = edat_inicial_treball; edat_actual < edat_fi_treball; edat_actual++) {
            for (int i = 0; i < 12; i++) {
                cobra();z
                pagaImpostos();   
            }
        }
    }

    public float getCobrat() {
        return cobrat;
    }

    public int getEdat(){
        return edat_actual;
    }

    @Override
    public String toString() {
        return String.format("%s -> edat: %-2d / total: %.2f",super.getName(),edat_fi_treball,cobrat);
    }

}
