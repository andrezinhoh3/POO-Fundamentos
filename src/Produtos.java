public class Produtos {

    //1. Atributo
    public String nome;
    private double preco;
    private int estoque;

    // METODO CONSTRUTOR
    public Produtos(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }
    // GETT - PEGAR
    public double getPreco() {
        return preco;
    }

    // SETT - MUDAR
    public void setPreco(double novoPreco){
        if(novoPreco > 0) {
            this.preco = novoPreco;
        }else System.out.println("Erro");

    }
    public void setEstoque(int novoEstoque){
        this.estoque = novoEstoque;
    }

    //2. Metodos
    public void adicionarEstoque(int quantidade) {
        estoque += quantidade;
    }

    public void realizarVenda(int  quantidade) {
            if (quantidade <= estoque ) {
                System.out.println("Venda realizada com sucesso " + nome);
                estoque -= quantidade;
            }else System.out.println("Produto fora de estoque");


    }
}

