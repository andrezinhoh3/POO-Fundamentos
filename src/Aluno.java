public class Aluno {

    // Atribuito
    public String nome;
    public double nota;

    // Metodo
    public Aluno(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }
    public void verificarStatus() {
        if (nota < 7) {
            System.out.println("Aluno: " + nome + " Foi Reprovado");
        } else System.out.println("Aluno: " + nome + " Foi Aprovado");
    }
}
