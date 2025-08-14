import java.util.Scanner;

public class ContaBancaria {

    //2. Atribuito
    public String titular;
    public double saldo;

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
