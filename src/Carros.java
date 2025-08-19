public class Carros extends Veiculo {
    // Atribuito
    public int numeroDePortas;

    // Contrutor Pai
    public Carros(String marca) {
        super(marca);
    }

    //Construtor

    public Carros(String marca, int numeroDePortas) {
        super(marca);
        this.numeroDePortas = numeroDePortas;
    }

    //Metodos
    // Get

    public int getNumeroDePortas() {
        return numeroDePortas;
    }
}
