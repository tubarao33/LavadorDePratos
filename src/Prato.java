public class Prato {

    private int numeroSerie;
    private NivelSujeira nivelSujeira;

    public Prato(int numeroSerie, NivelSujeira nivelSujeira) {
        this.numeroSerie = numeroSerie;
        this.nivelSujeira = nivelSujeira;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public NivelSujeira getNivelSujeira() {
        return nivelSujeira;
    }

    @Override
    public String toString() {
        return "Prato " + numeroSerie + " (" + nivelSujeira + ")";
    }
}