public class Lavador implements Runnable {

    private Escorredor escorredor;
    private PratosSujosFactory factory;
    private boolean done;

    public Lavador(Escorredor escorredor) {
        this.escorredor = escorredor;
        this.factory = new PratosSujosFactory();
        this.done = false;
    }

    public void stop() {
        done = true;
    }

    @Override
    public void run() {
        
        for (int i = 1; i <= 500; i++) {
            if (done) break;

            try {
                Prato prato = factory.criarPrato();
                System.out.println("Lavando " + prato);

                if (prato.getNivelSujeira() == NivelSujeira.BAIXO) {
                    Thread.sleep(3); 
                } else if (prato.getNivelSujeira() == NivelSujeira.MEDIO) {
                    Thread.sleep(5); 
                } else {
                    Thread.sleep(10); 
                }

                escorredor.colocarPrato(prato);

            } catch (InterruptedException e) {
                System.out.println("Lavador encerrado.");
                break;
            }
        }
        
        
        System.out.println("Lavador lavou todos os 500 pratos!");
        stop();
    }
}
