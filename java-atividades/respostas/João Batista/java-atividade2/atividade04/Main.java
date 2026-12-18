// Atividade 4 - Sistema de Produtos (teste)
public class Main {

    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Celular", 1800.00, 12);
        ProdutoAlimenticio alimenticio1 = new ProdutoAlimenticio("Arroz 5kg", 25.00, "10/12/2026");
        ProdutoAlimenticio alimenticio2 = new ProdutoAlimenticio("Feijão 1kg", 8.00, "15/11/2026");

        eletronico1.exibirProduto();
        eletronico2.exibirProduto();
        alimenticio1.exibirProduto();
        alimenticio2.exibirProduto();
    }
}
