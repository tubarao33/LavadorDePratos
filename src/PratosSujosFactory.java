import java.util.Random;

public class PratosSujosFactory {

    private int contador = 0;
    private Random random = new Random();

    public Prato criarPrato() {

        contador++;

        int valor = random.nextInt(100);

        NivelSujeira sujeira;

        if (valor < 30) {
            sujeira = NivelSujeira.BAIXO;
        } else if (valor < 90) {
            sujeira = NivelSujeira.MEDIO;
        } else {
            sujeira = NivelSujeira.ENGORDURADO;
        }

        return new Prato(contador, sujeira);
    }
}