package atividade4;

public class Main {

    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 4500.0, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 150.0, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 5kg", 10.0, "23/02/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Biscoito", 3.0, "22/01/2027");

        System.out.println("=== Eletrônico 1 ===");
        eletronico1.exibirProduto();

        System.out.println();

        System.out.println("=== Eletrônico 2 ===");
        eletronico2.exibirProduto();

        System.out.println();

        System.out.println("=== Alimentício 1 ===");
        alimento1.exibirProduto();

        System.out.println();

        System.out.println("=== Alimentício 2 ===");
        alimento2.exibirProduto();
    }
}