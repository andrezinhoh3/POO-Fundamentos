//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // STATIC - NAO USA PROGRAMACAO ORIENTADA A OBJETOS
    public static void main(String[] args) {
        // Produto - tamanho, preco, cor, unidade, marca, nome

        // Criando Produtos
//         TIPO NOME = new TIPO();
//        Produto prod1 = new Produto();
        //              Instanciar a Classe
//        prod1.nome = "Monitor";
//        prod1.preco = 850.00;
//        prod1.marca = "Dell";
///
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
        // METODO CONSTRUTOR
        Carro carro1 = new Carro("i30", "Hyundai",2012, "Carro 2.0, 4 portas, Ar e travas eletricas, Gasolina.");

        // SEM CONSTRUTOR
//        carro1.marca = "i30";
//        carro1.modelo = "Hyundai";
//        carro1.ano = 2012;
//        carro1.descricao = "Carro 2.0, 4 portas, Ar e travas eletricas, Gasolina.";
//        carro1.mostrarInformacoes();

        // METODO CONSTRUTOR
//        Carro carro2 = new Carro("Fiat Argo", "Fiat", 2025, "Carro 1.0, 4 portas, Ar e travas eletricas, Alcool, direcao eletrica");

        // SEM CONTRUTOR
//        carro2.marca = "Fiat Argo";
//        carro2.modelo = "Fiat";
//        carro2.ano = 2025;
//        carro2.descricao = "Carro 1.0, 4 portas, Ar e travas eletricas, Alcool, direcao eletrica";
//        carro2.mostrarInformacoes();

//        // Atividade Musica
        // METODO COM CONSTRUTOR
//        Musica minhaMusica = new Musica("Bohemian Rhapsody", "Queen", 355);

        // METODO SEM CONSTRUTOR
//        Musica minhaMusica = new Musica();
//        minhaMusica.titulo = "Bohemian Rhapsody";
//        minhaMusica.artista = "Queen";
//        minhaMusica.duracaoEmSegundos = 355;
//        System.out.println("Tocando agora: " + minhaMusica.titulo);
//        System.out.println("Artista: " + minhaMusica.artista);
//        minhaMusica.exibirFichaTecnica();
//
//        // Aluno
        // METODO CONSTRUTOR
//        Aluno aluno1 = new Aluno("Carlos", 8.5);

        // SEM CONSTRUTOR
//        aluno1.nome = "Carlos";
//        aluno1.nota = 8.5;
//        aluno1.verificarStatus();
//
//     // METODO CONSTRUTOR
//        Aluno aluno2 = new Aluno("Ana", 6.0);
//
//     // SEM CONSTRUTOR
//        aluno2.nome = "Ana";
//        aluno2.nota = 6.0;
//        aluno2.verificarStatus();

        // Conta Bancaria
//        ContaBancaria minhaConta = new ContaBancaria();
//        minhaConta.titular = "Juliana";
//        minhaConta.getSaldo() = 1000.0;
//
//        minhaConta.depositar(500.0);
//        System.out.println("Novo saldo: " + minhaConta.saldo);
//
//        minhaConta.sacar(200.0);
//        System.out.println("Saldo após saque: " + minhaConta.saldo);
//
//        minhaConta.sacar(1500.0);
//        System.out.println("Saldo final: " + minhaConta.saldo);

        // USANDO CONSTRUTOR E ENCAPSULAMENTO
//        ContaBancaria minhaConta = new ContaBancaria("Juliana",1000.0);
//        minhaConta.depositar(500);
//        System.out.println("Saldo atual: " + minhaConta.getSaldo());

        // Produtos
//        Produtos notebook = new Produtos();
//        notebook.nome = "Notebook Gamer";
//        notebook.preco = 4500.00;
//        notebook.estoque = 10;
//
//        notebook.adicionarEstoque(5);
//        System.out.println("Estoque atual: " + notebook.estoque);
//
//        notebook.realizarVenda(8);
//        System.out.println("Estoque após venda: " + notebook.estoque);
//
//
//        notebook.realizarVenda(10);
//
//
//        notebook.nome = "Macbook";
//        notebook.preco = 7000.99;
//        notebook.estoque = 4;

        // USANDO CONSTRUTOR E ENCAPSULAMENTO
//        Produtos prod1 = new Produtos("Notebook gamer", 4500.0, 10);
//        System.out.println("Preco inicial: " + prod1.getPreco());
//        prod1.setPreco(-100);
//        prod1.setPreco(4000.0);
//        System.out.println("Novo preco: " + prod1.getPreco());

        // PERSONAGEM JOGO
//        PersonagemJogo heroi = new PersonagemJogo();
//        heroi.nome = "Aragorn";
//        heroi.nivel = 5;
//        heroi.pontosDeVida = 100;
//
//        heroi.exibirStatus();
//
//        heroi.receberDano(25);
//        heroi.subirDeNivel();
//
//        System.out.println("Após a batalha");
//        heroi.exibirStatus();

        // USANDO CONSTRUTOR E ENCAPSULAMENTO
//        PersonagemJogo heroi = new PersonagemJogo("Aragorn", 5, 100);
//        heroi.exibirStatus();
//
//        heroi.receberDano(30);
//        System.out.println("PV apos dano: " + heroi.getPontosDeVida());
//
//        heroi.receberDano(80);
//        System.out.println("PV apos dano: " + heroi.getPontosDeVida());

        // HERANCA
        // Uma clase pode herdar atributos/metodos de outra
//        private - pertence somente a classe
//        public - acessivel a qualquer um
//        protected - acessivel a classe e aos filhos

        // Pessoa e Atleta
//        Atleta jogador = new Atleta("André", "Futebol");
//        System.out.println("Nome: " + jogador.getNome()); // Herdado de Pessoa
//        System.out.println("Esporte: " + jogador.getEsporte()); //

        // Veiculo
//        Carros primeiroCarro = new Carros("Gol", 2);
//        Bicicleta primeiraBicicleta = new Bicicleta("Galo", 6);
//
//        System.out.println("Carro: " + primeiroCarro.getMarca() + " com " + primeiroCarro.getNumeroDePortas() + " Portas. ");
//        System.out.println("Bicicleta: " + primeiraBicicleta.getMarca() + " com " + primeiraBicicleta.getNumeroDeMarcha() + " Marchas.");

        //Funcionario e Gerentes
//        Gerente chefe = new Gerente("Roberto",9500.0, "Vendas");
//        System.out.println("Nome: " + chefe.getNome());
//        System.out.println("Salario: " + chefe.getSalario());
//        System.out.println("Departamento: " + chefe.getDepartamento());

        // Produto e Livros
//           Livro meuLivro = new Livro("Pais das maravilhas", 29.50, "larissa");
//           meuLivro.exbirDetalhes();

        // ABSTRACAO
        // Focar no que faz e nao no como faz
        // -- INTERFACE
        // Separ as coisas, para evitar de mexer em uma classe e ter que mexer em outra

    }
}