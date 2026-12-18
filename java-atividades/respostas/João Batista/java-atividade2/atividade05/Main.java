// Atividade 5 - Sistema Bancário (teste)
public class Main {

    public static void main(String[] args) {
        ContaCorrente contaCorrente1 = new ContaCorrente("João Batista", 1000.00, 5.00);
        ContaPoupanca contaPoupanca1 = new ContaPoupanca("Maria Clara", 2000.00, 0.5);

        contaCorrente1.exibirSaldo();
        contaCorrente1.depositar(500.00);
        contaCorrente1.sacar(200.00);
        contaCorrente1.exibirSaldo();
        System.out.println();

        contaPoupanca1.exibirSaldo();
        contaPoupanca1.depositar(300.00);
        contaPoupanca1.sacar(400.00);
        contaPoupanca1.exibirSaldo();
    }
}
