package atividade7;
public class MaterialBiblioteca {

    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public int calcularPrazoEmprestimo() {
        return 0;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + getTitulo());
        System.out.println("Ano de publicação: " + getAnoPublicacao());
        System.out.println("Prazo de empréstimo: " + calcularPrazoEmprestimo() + " dias");
    }
}
