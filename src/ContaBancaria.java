import java.util.Scanner;

public class ContaBancaria {

    //2. Atribuito
    public String titular;
    // ENCAPSULAMENTO
    private double saldo;

    // GETT
    public double getSaldo() {
        return saldo;
    }

    // METODO CONSTRUTOR
    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    //3. Metodo
    public void depositar(double valor) {
        saldo += valor;

    }
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        }else {
            System.out.println("Saldo insuficiente");
        }
    }


}
