// Atividade 4 - Sistema de Produtos (subclasse)
public class ProdutoAlimenticio extends Produto {

    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    // Desconto de 5% para produtos alimentícios
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirProduto() {
        System.out.println("Tipo: Produto Alimentício");
        super.exibirProduto();
        System.out.println("Data de validade: " + dataValidade);
        System.out.println("Desconto (5%): R$ " + calcularDesconto());
        System.out.println("Preço final: R$ " + (getPreco() - calcularDesconto()));
        System.out.println("---------------------");
    }
}
