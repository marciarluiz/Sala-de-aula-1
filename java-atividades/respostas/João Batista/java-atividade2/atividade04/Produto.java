// Atividade 4 - Sistema de Produtos (superclasse)
public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    // Sem desconto na classe geral; as subclasses sobrescrevem este método
    // Retorna o valor do desconto (em reais)
    public double calcularDesconto() {
        return 0;
    }

    public void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço original: R$ " + preco);
    }
}
