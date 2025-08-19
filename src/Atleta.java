public class Atleta extends Pessoa{
    // Atribuitos
    public String esporte;

    // Construtor - PAI
    public Atleta(String nome) {
        super(nome);
    }

    // Construtor
    public Atleta(String nome, String esporte) {
        super(nome);
        this.esporte = esporte;
    }

    // Metodos
    public String getEsporte() {
        return esporte;
    }
}
