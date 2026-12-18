// Atividade 5 - Sistema Bancário (subclasse)
public class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    // Na conta corrente, o saque desconta também a taxa fixa
    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
        } else if (total > getSaldo()) {
            System.out.println("Saldo insuficiente para o saque com a taxa.");
        } else {
            setSaldo(getSaldo() - total);
            System.out.println("Saque de R$ " + valor + " realizado (taxa de R$ " + taxaSaque + ").");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Conta Corrente");
        super.exibirSaldo();
        System.out.println("Taxa de saque: R$ " + taxaSaque);
        System.out.println("---------------------");
    }
}
