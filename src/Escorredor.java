public class Escorredor {

    private Prato[] buffer;

    private int inicio;
    private int fim;
    private int quantidade;
    private int MAX;

    private boolean done;

    public Escorredor(int max) {
      
        this.MAX = max; 

        buffer = new Prato[MAX];

        inicio = 0;
        fim = 0;
        quantidade = 0;

        done = false;
    }

    public synchronized void stop() {
        done = true;
        notifyAll();
    }

    public synchronized int getQuantidade() {
        return this.quantidade;
    }

    public synchronized void colocarPrato(Prato prato)
            throws InterruptedException {

        while (quantidade == MAX && !done) {
            System.out.println("Escorredor cheio. Lavador aguardando...");
            wait();
        }

        if (done) {
            return;
        }

        buffer[fim] = prato;

        System.out.println(prato + " colocado no escorredor.");

        fim = (fim + 1) % MAX;
        quantidade++;

        System.out.println("Quantidade no escorredor: " + quantidade);

        notifyAll();
    }

    public synchronized Prato retirarPrato()
            throws InterruptedException {

        while (quantidade == 0 && !done) {
            System.out.println("Escorredor vazio. Enxugador aguardando...");
            
           
            wait(); 
        }

        
        if (done && quantidade == 0) {
            return null;
        }

        Prato prato = buffer[inicio];
        buffer[inicio] = null;

        System.out.println(prato + " retirado do escorredor.");

        inicio = (inicio + 1) % MAX;
        quantidade--;

        System.out.println("Quantidade no escorredor: " + quantidade);

        notifyAll();

        return prato;
    }
}
