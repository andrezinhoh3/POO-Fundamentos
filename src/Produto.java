
// public class NOME {}
// Produto - nome da classe sempre com a primeira letra MAISCULA
public class Produto {
    // 1. Atributo
    // public TIPO NOME;
    // nome, tamanho, preco, cor, unidade, marca

    // PRIVATE SO A CLASSE MAE PODE ACESSAR!!
    private String nome;
    private double tamanho;
    private double preco;
    private String cor;
    private int unidade;
    private String marca;

    // GETTERS E SETTERS
    // GET - PEGAR
    public String getNome() {
        return nome;
    }
    // SET - DEFINIR, MUDAR
    public void setNome(String nome) {
        this.nome = nome;
    }

    // 2. Método


    // METODO CONSTRUTOR
    //
    public Produto(String nome, double preco, String marca, double tamanho) {
        this.nome = nome;
        this.preco = preco;
        this.marca = marca;
        this.tamanho = tamanho;
    }

    // Mostra informacao do Produto
    // STATIC - NAO USA PROGRAMACAO ORIENTADA A OBJETOS
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Marca: " + marca);

    }
}
