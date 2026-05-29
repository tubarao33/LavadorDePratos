public class App {

    private Thread threadLavador;
    private Thread threadEnxugador;

    private Lavador lavador;
    private Enxugador enxugador;
    private Escorredor escorredor;

    public void work() {
        escorredor = new Escorredor(20);
        lavador = new Lavador(escorredor);
        enxugador = new Enxugador(escorredor);

        threadLavador = new Thread(lavador);
        threadEnxugador = new Thread(enxugador);

        threadLavador.start();
        threadEnxugador.start();
    }

    public static void main(String[] args) throws InterruptedException {
        App app = new App();

        System.out.println("Iniciando simulação de 500 pratos...");
        app.work();

       
        app.threadLavador.join(); 

        
        app.lavador.stop();
        app.enxugador.stop();
        app.escorredor.stop();

        
        app.threadEnxugador.join(); 

        System.out.println("Programa encerrado com sucesso.");
    }
}
