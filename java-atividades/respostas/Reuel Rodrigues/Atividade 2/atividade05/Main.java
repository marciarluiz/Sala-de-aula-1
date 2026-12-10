public class Main {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente("João", 500, 5);
        ContaPoupanca poupanca = new ContaPoupanca("Maria", 1000, 0.5);

        corrente.depositar(200);
        corrente.sacar(100);
        corrente.exibirSaldo();

        poupanca.depositar(300);
        poupanca.sacar(150);
        poupanca.exibirSaldo();
    }
}
