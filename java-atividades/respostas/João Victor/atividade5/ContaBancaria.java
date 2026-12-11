package atividade5;

public class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo >= 0 ? saldo : 0;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido. Use um valor positivo.");
            return;
        }
        saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado.");
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido. Use um valor positivo.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para o saque.");
            return;
        }
        saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado.");
    }

    public void exibirSaldo() {
        System.out.println("Saldo de " + titular + ": R$ " + saldo);
    }
}
