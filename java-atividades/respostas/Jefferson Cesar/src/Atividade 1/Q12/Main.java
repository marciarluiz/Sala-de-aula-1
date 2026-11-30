public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        Produto p2 = new Produto();

        p1.nome = "Mouse";
        p1.preco = 50;
        p1.quantidade = 10;

        p2.nome = "Teclado";
        p2.preco = 100;
        p2.quantidade = 5;

        p1.retirarEstoque(5);
        p1.retirarEstoque(3);

        p2.retirarEstoque(10);
        p2.retirarEstoque(2);

        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}