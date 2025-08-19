public class Livro extends Produtoo {
    public String autor;

    //Contrutor
    public Livro(String nome, double preco, String autor) {
        super(nome, preco);
        this.autor = autor;
    }

    // Metodos
    public void exbirDetalhes () {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Autor: " + autor);
    }
}
