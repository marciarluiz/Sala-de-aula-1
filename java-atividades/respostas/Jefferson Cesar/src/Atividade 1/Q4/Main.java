public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto(10, 50, "Mouse");
        Produto p2 = new Produto(5, 100, "Teclado");
        Produto p3 = new Produto(3, 800, "Monitor");

        p1.aplicarDesconto(10);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();
    }
}