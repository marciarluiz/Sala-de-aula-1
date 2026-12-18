// Atividade 1 - Sistema de Funcionários (teste)
public class Main {

    public static void main(String[] args) {
        Gerente gerente1 = new Gerente("Carlos Silva", 5000.00, 1500.00);
        Vendedor vendedor1 = new Vendedor("Ana Souza", 2500.00, 800.00);

        gerente1.exibirDados();
        vendedor1.exibirDados();
    }
}
