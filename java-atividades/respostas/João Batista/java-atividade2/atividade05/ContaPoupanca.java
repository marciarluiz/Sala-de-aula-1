// Atividade 5 - Sistema Bancário (subclasse)
public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    // Na conta poupança, o saque é sem cobrança de taxa
    @Override
    public void sacar(double valor) {
        super.sacar(valor);
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Conta Poupança");
        super.exibirSaldo();
        System.out.println("Taxa de rendimento: " + taxaRendimento + "%");
        System.out.println("---------------------");
    }
}
