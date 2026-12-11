package atividade5;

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

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido. Use um valor positivo.");
            return;
        }
        double total = valor + taxaSaque;
        if (total > getSaldo()) {
            System.out.println("Saldo insuficiente para o saque.");
            return;
        }
        setSaldo(getSaldo() - total);
        System.out.println("Saque de R$ " + valor + " realizado. Taxa cobrada: R$ " + taxaSaque);
    }
}