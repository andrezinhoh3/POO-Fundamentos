public class PersonagemJogo {

    // 1. Atribuito
    public String nome;
    private int nivel;
    private int pontosDeVida;

    // METODOS CONSTRUTOR
    public PersonagemJogo(String nome, int nivel, int pontosDeVida) {
        this.nome = nome;
        this.nivel = nivel;
        this.pontosDeVida = pontosDeVida;
    }

    // GETT - PEGAR
    public String getNome() {

        return nome;
    }

    public int getPontosDeVida() {
        return pontosDeVida;
    }

    public int getNivel() {
        return nivel;
    }

    // 2. Metodos
    public void receberDano(int dano) {
        pontosDeVida -= dano;
        if (pontosDeVida < 0) {
           pontosDeVida = 0;
        }
    }
    public void subirDeNivel() {
        nivel++;
    }

    public void exibirStatus() {
        System.out.println("Nome: " + nome);
        System.out.println("Nivel: " + nivel);
        System.out.println("Pv: " + pontosDeVida);
    }
}
