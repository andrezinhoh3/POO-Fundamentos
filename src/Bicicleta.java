public class Bicicleta extends Veiculo{
    // Atribuito
    public int numeroDeMarcha;

    //Construtor - Pai
    public Bicicleta(String marca) {
        super(marca);
    }

    //Construtor

    public Bicicleta(String marca, int numeroDeMarcha) {
        super(marca);
        this.numeroDeMarcha = numeroDeMarcha;
    }

    // Metodos
    // Get

    public int getNumeroDeMarcha() {
        return numeroDeMarcha;
    }
}
