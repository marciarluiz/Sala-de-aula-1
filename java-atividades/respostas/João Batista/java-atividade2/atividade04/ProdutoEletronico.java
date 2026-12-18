// Atividade 4 - Sistema de Produtos (subclasse)
public class ProdutoEletronico extends Produto {

    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    // Desconto de 10% para produtos eletrônicos
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        System.out.println("Tipo: Produto Eletrônico");
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
        System.out.println("Desconto (10%): R$ " + calcularDesconto());
        System.out.println("Preço final: R$ " + (getPreco() - calcularDesconto()));
        System.out.println("---------------------");
    }
}
