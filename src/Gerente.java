public class Gerente extends Funcionario {
    public String departamento;

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    // Contrutor

    public Gerente(String nome, double salario, String departamento) {
        super(nome, salario);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }
}

