
// public class NOME {}
// Produto - nome da classe sempre com a primeira letra MAISCULA
public class Produto {
    // 1. Atributo
    // public TIPO NOME;
    // nome, tamanho, preco, cor, unidade, marca
    public String nome;
    public double tamanho;
    public double preco;
    public String cor;
    public int unidade;
    public String marca;

    // 2. Método
    // Mostra informacao do Produto
    // STATIC - NAO USA PROGRAMACAO ORIENTADA A OBJETOS
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Marca: " + marca);

    }
}
