public class Motor extends Thread {
    private int potenciaObjetivo;
    private int potenciaActual;
    private boolean motorEnMarcha = true;
    public Motor(String nombre) {
        super(nombre);
        potenciaActual = 0;
        potenciaObjetivo = 0;
    }

    public void setPotencia(int p){
        potenciaObjetivo = p;
    }

    @Override 
    public void run() {
        while (motorEnMarcha) {
            if (potenciaObjetivo == 0) {
                motorEnMarcha=false;
            }

            while (potenciaActual!=potenciaObjetivo) {
                if (potenciaActual < potenciaObjetivo) {
                    potenciaActual++;
                }
                if (potenciaActual > potenciaObjetivo) {
                    potenciaActual--;
                } 
                    
                
            }
        }
    }

    public void imprimirPotencias(boolean increment,int pA, int pO){
        if (increment) {
        System.out.println("Motor " + getName() + "Incre." + );  
        }
    }

}
