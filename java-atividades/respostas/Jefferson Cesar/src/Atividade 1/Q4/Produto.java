public class Produto  {
    String nome;
    double preco;
    int quantidade;

    Produto(int quantidade, double preco, String nome) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Produto() {
        //TODO Auto-generated constructor stub
    }

    double calcularValorEstoque() {
        return preco * quantidade;
    }

    void aplicarDesconto(double percentual) {
        preco -= preco * percentual / 100;
    }

    void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Estoque: R$ " + calcularValorEstoque());
    }

    public void retirarEstoque(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'retirarEstoque'");
    }

    public void mostrarEstoque() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mostrarEstoque'");
    }
}