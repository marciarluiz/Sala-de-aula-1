// Atividade 9 - Cadastro de Livros
public class Livro {

    private String titulo;
    private String autor;
    private int numeroPaginas;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void abrirLivro() {
        System.out.println("O livro \"" + titulo + "\" foi aberto.");
    }

    public void fecharLivro() {
        System.out.println("O livro \"" + titulo + "\" foi fechado.");
    }

    public void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("---------------------");
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 256);
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 96);
        Livro livro3 = new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 264);

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();
        System.out.println();

        livro2.mostrarDetalhes();
        livro2.abrirLivro();
        livro2.fecharLivro();
        System.out.println();

        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.fecharLivro();
    }
}
