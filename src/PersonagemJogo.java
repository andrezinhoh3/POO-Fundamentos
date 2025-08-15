public class PersonagemJogo {

    // 1. Atribuito
    public String nome;
    public int nivel;
    public int pontosDeVida;

    // 2. Metodos
    public void receberDano(int dano) {

        pontosDeVida -= dano;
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
