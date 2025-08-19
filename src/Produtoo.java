public class Produtoo {
    public String nome;
    public double preco;

    //Contrutor
    public Produtoo(String nome, double salario) {
        this.nome = nome;
        this.preco = salario;
    }

    // Get
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
