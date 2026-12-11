package atividade5;

public class Main {

    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João Victor", 1000.0, 5.0);
        ContaPoupanca poupanca = new ContaPoupanca("Fernanda", 2000.0, 0.5);

        System.out.println("=== Conta Corrente ===");
        corrente.exibirSaldo();
        corrente.depositar(550.0);
        corrente.sacar(200.0);
        corrente.sacar(5000.0);
        corrente.exibirSaldo();

        System.out.println();

        System.out.println("=== Conta Poupança ===");
        poupanca.exibirSaldo();
        poupanca.depositar(400.0);
        poupanca.sacar(500.0);
        poupanca.sacar(-50.0);
        poupanca.exibirSaldo();
    }
}
