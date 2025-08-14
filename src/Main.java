//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // STATIC - NAO USA PROGRAMACAO ORIENTADA A OBJETOS
    public static void main(String[] args) {
        // Produto - tamanho, preco, cor, unidade, marca, nome

        // Criando Produtos
        // TIPO NOME = new TIPO();
//        Produto prod1 = new Produto();
//        //              Instanciar a Classe
//        prod1.nome = "Monitor";
//        prod1.preco = 850.00;
//        prod1.marca = "Dell";
//
//        prod1.mostrarInformacoes();
//
//        Produto prod2 = new Produto();
//        prod2.nome = "Notebook";
//        prod2.preco = 3000.00;
//        prod2.marca = "Dell";
//
//        prod2.mostrarInformacoes();
//
//        //Criando Carros
//        Carro carro1 = new Carro();
//        carro1.marca = "i30";
//        carro1.modelo = "Hyundai";
//        carro1.ano = 2012;
//        carro1.descricao = "Carro 2.0, 4 portas, Ar e travas eletricas, Gasolina.";
//        carro1.mostrarInformacoes();
//
//        Carro carro2 = new Carro();
//        carro2.marca = "Fiat Argo";
//        carro2.modelo = "Fiat";
//        carro2.ano = 2025;
//        carro2.descricao = "Carro 1.0, 4 portas, Ar e travas eletricas, Alcool, direcao eletrica";
//        carro2.mostrarInformacoes();

        // Atividade Musica
        Musica minhaMusica = new Musica();
        minhaMusica.titulo = "Bohemian Rhapsody";
        minhaMusica.artista = "Queen";
        minhaMusica.duracaoEmSegundos = 355;
        System.out.println("Tocando agora: " + minhaMusica.titulo);
        System.out.println("Artista: " + minhaMusica.artista);

        // Aluno
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Carlos";
        aluno1.nota = 8.5;
        aluno1.verificarStatus();

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Ana";
        aluno2.nota = 6.0;
        aluno2.verificarStatus();
    }
}