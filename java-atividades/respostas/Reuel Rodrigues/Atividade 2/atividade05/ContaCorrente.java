public class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = Math.max(taxaSaque, 0);
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = Math.max(taxaSaque, 0);
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0) {
            super.sacar(valor + taxaSaque);
        } else {
            System.out.println("Valor de saque inválido.");
        }
    }
}
