public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Aluno();
        Pessoa p2 = new Professor();
        Pessoa p3 = new Pessoa();
        p1.apresentar();
        p2.apresentar();
        p3.apresentar();

        Aluno aluno = new Aluno();
        aluno.estudar();

        AlunoUniversitario alunouniversitario = new AlunoUniversitario();
        alunouniversitario.fazerProva();

    }
}