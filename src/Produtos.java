public class Produtos {

    //1. Atributo
    public String nome;
    public double preco;
    public int estoque;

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

