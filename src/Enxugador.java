import java.util.Random;

public class Enxugador implements Runnable {

    private Escorredor escorredor;
    private boolean done;
    private Random random;

    public Enxugador(Escorredor escorredor) {
        this.escorredor = escorredor;
        this.done = false;
        this.random = new Random();
    }

    public void stop() {
        done = true;
    }

    @Override
    public void run() {
      
        while (!done || escorredor.getQuantidade() > 0) {
            try {
                Prato prato = escorredor.retirarPrato();

                if (prato == null) {
                    continue; 
                }

                System.out.println("Enxugando " + prato);

              
               // int tempo = random.nextInt(8) + 3;
                // Thread.sleep(tempo); 

                System.out.println(prato + " enxugado.");

            } catch (InterruptedException e) {
                System.out.println("Enxugador encerrado.");
                break;
            }
        }
        System.out.println("Enxugador terminou de limpar todo o escorredor!");
    }
}

