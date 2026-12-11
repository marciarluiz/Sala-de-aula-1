package atividade1;

public class Main {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("João Victor", 5000.0, 1500.0);
        Vendedor vendedor = new Vendedor("Marcia", 3500.0, 800.0);

        System.out.println("=== Gerente ===");
        gerente.exibirDados();

        System.out.println();

        System.out.println("=== Vendedor ===");
        vendedor.exibirDados();
    }
}