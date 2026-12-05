public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3000, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Celular", 1500, 12);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz", 30, "10/05/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite", 6, "20/01/2027");

        eletronico1.exibirProduto();
        System.out.println();
        eletronico2.exibirProduto();
        System.out.println();
        alimento1.exibirProduto();
        System.out.println();
        alimento2.exibirProduto();
        System.out.println();
    }
}
