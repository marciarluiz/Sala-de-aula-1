public class Main {
    public static void main(String[] args) {
        contaBancaria conta1 = new contaBancaria();

        conta1.titular = "João";
        conta1.numeroConta = 123;
        conta1.saldo = 500;

        conta1.depositar(200);
        conta1.sacar(100);

        conta1.exibirSaldo();
    }
}