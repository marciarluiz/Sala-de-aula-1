public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        Aluno a2 = new Aluno();

        a1.nome = "João";
        a1.nota1 = 8;
        a1.nota2 = 9;

        a2.nome = "Maria";
        a2.nota1 = 5;
        a2.nota2 = 6;

        a1.exibirResultado();
        a2.exibirResultado();
    }
}
