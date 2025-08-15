    // 1. Classe
public class Carro {

    //2. Atributos
    public String descricao;
    public String marca;
    public String modelo;
    public int ano;

    //3. Metodo
    // Metodo Construtor
    public Carro(String marca, String modelo, int ano, String descricao){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.descricao = descricao;

    }
    public void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Descricao: " + descricao);
    }
}
