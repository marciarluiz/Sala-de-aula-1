public class Aluno {
    String nome;
    double nota1;
    double nota2;
    public int matricula;
    public String curso;
    public int idade;

    void exibirResultado() {
        double media = (nota1 + nota2) / 2;
        System.out.println("Nome: " + nome);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + media);
    }

    public void exibirDados() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exibirDados'");
    }
}
